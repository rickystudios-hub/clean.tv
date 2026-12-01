package app.modus.cleantv;

import com.getcapacitor.JSObject;
import com.getcapacitor.Plugin;
import com.getcapacitor.PluginCall;
import com.getcapacitor.PluginMethod;
import com.getcapacitor.annotation.CapacitorPlugin;

import java.io.File;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

import dadb.AdbKeyPair;
import dadb.AdbShellResponse;
import dadb.Dadb;

@CapacitorPlugin(name = "Adb")
public class AdbPlugin extends Plugin {
    private Dadb dadb;
    private final ExecutorService executor = Executors.newSingleThreadExecutor();

    @PluginMethod
    public void connect(PluginCall call) {
        String host = call.getString("host");
        Integer portObj = call.getInt("port", 5555);
        int port = (portObj != null) ? portObj : 5555;

        if (host == null || host.trim().isEmpty()) {
            call.reject("Informe o IP da TV.");
            return;
        }

        executor.execute(() -> {
            try {
                if (dadb != null) {
                    try { dadb.close(); } catch (Exception ignored) {}
                    dadb = null;
                }

                File privateKey = new File(getContext().getFilesDir(), "adbkey");
                File publicKey = new File(getContext().getFilesDir(), "adbkey.pub");

                if (!privateKey.exists() || !publicKey.exists()) {
                    AdbKeyPair.generate(privateKey, publicKey);
                }

                AdbKeyPair keyPair = AdbKeyPair.read(privateKey, publicKey);
                dadb = Dadb.create(host.trim(), port, keyPair);

                AdbShellResponse res = dadb.shell("getprop ro.product.model");
                String model = res.getAllOutput().trim();

                JSObject ret = new JSObject();
                ret.put("connected", true);
                ret.put("model", model.isEmpty() ? "Android TV" : model);
                call.resolve(ret);
            } catch (Exception e) {
                dadb = null;
                call.reject("Falha na conexão ADB: " + e.getMessage());
            }
        });
    }

    @PluginMethod
    public void shell(PluginCall call) {
        String command = call.getString("command");
        if (command == null || command.trim().isEmpty()) {
            call.reject("Comando vazio.");
            return;
        }
        if (dadb == null) {
            call.reject("Nenhuma TV conectada.");
            return;
        }

        executor.execute(() -> {
            try {
                AdbShellResponse res = dadb.shell(command);
                JSObject ret = new JSObject();
                ret.put("output", res.getAllOutput());
                ret.put("exitCode", res.getExitCode());
                call.resolve(ret);
            } catch (Exception e) {
                call.reject("Erro ao executar comando: " + e.getMessage());
            }
        });
    }

    @PluginMethod
    public void disconnect(PluginCall call) {
        executor.execute(() -> {
            try {
                if (dadb != null) {
                    dadb.close();
                    dadb = null;
                }
                JSObject ret = new JSObject();
                ret.put("connected", false);
                call.resolve(ret);
            } catch (Exception e) {
                call.reject(e.getMessage());
            }
        });
    }
}
