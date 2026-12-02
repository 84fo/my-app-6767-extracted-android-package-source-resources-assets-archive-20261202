package fm;

import android.util.Log;
import com.roblox.universalapp.messagebus.MessageBus;
import java.io.DataInputStream;
import java.io.IOException;
import java.net.BindException;
import java.net.ServerSocket;
import java.net.Socket;
import java.net.SocketException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.RejectedExecutionException;
import org.json.JSONException;
import org.json.JSONObject;
import p016an.C0213a;

/* JADX INFO: renamed from: fm.u */
/* JADX INFO: loaded from: classes2.dex */
public class C5263u {

    /* JADX INFO: renamed from: b */
    public int f20806b;

    /* JADX INFO: renamed from: a */
    public ServerSocket f20805a = null;

    /* JADX INFO: renamed from: d */
    public boolean f20808d = false;

    /* JADX INFO: renamed from: c */
    public ExecutorService f20807c = Executors.newSingleThreadExecutor();

    /* JADX INFO: renamed from: b */
    public int m24352b() {
        return this.f20806b;
    }

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ void m24353c() {
        while (this.f20808d) {
            try {
                m24356f(this.f20805a.accept());
            } catch (SocketException e10) {
                if (this.f20808d) {
                    Log.e("MagicLoginSocketHelperServer", "SocketException while accepting connection: " + e10.toString());
                    return;
                }
                return;
            } catch (IOException e11) {
                Log.e("MagicLoginSocketHelperServer", "IOException while accepting connection: " + e11.toString());
                return;
            }
        }
    }

    /* JADX INFO: renamed from: d */
    public synchronized void m24354d() {
        try {
            if (this.f20808d) {
                return;
            }
            ExecutorService executorService = this.f20807c;
            if (executorService == null || executorService.isShutdown()) {
                this.f20807c = Executors.newSingleThreadExecutor();
            }
            try {
                try {
                    ServerSocket serverSocket = this.f20805a;
                    if (serverSocket != null && !serverSocket.isClosed()) {
                        this.f20805a.close();
                    }
                    ServerSocket serverSocket2 = new ServerSocket(0);
                    this.f20805a = serverSocket2;
                    this.f20806b = serverSocket2.getLocalPort();
                    this.f20808d = true;
                    try {
                        this.f20807c.execute(new Runnable() { // from class: fm.t
                            @Override // java.lang.Runnable
                            public final void run() {
                                this.f20804a.m24353c();
                            }
                        });
                    } catch (RejectedExecutionException e10) {
                        Log.e("MagicLoginSocketHelperServer", "RejectedExecutionException while starting executor: " + e10.toString());
                    }
                } catch (BindException e11) {
                    Log.e("MagicLoginSocketHelperServer", "BindException while creating server socket: " + e11.toString());
                }
            } catch (IOException e12) {
                Log.e("MagicLoginSocketHelperServer", "IOException while creating server socket: " + e12.toString());
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* JADX INFO: renamed from: e */
    public synchronized void m24355e() {
        this.f20808d = false;
        ServerSocket serverSocket = this.f20805a;
        if (serverSocket != null && !serverSocket.isClosed()) {
            try {
                this.f20805a.close();
            } catch (IOException e10) {
                Log.e("MagicLoginSocketHelperServer", "IOException while closing server socket: " + e10.toString());
            }
        }
        this.f20806b = 0;
    }

    /* JADX INFO: renamed from: f */
    public void m24356f(Socket socket) {
        try {
            String utf = new DataInputStream(socket.getInputStream()).readUTF();
            socket.close();
            try {
                JSONObject jSONObject = new JSONObject(utf);
                jSONObject.put(C0213a.m706l(), C0213a.m698d());
                MessageBus messageBus = MessageBus.getInstance();
                if (messageBus != null) {
                    messageBus.publish(C0213a.m707m(), jSONObject);
                } else {
                    Log.e("MagicLoginSocketHelperServer", "Magic Login could not find message bus on connectionInit");
                }
            } catch (JSONException e10) {
                Log.e("MagicLoginSocketHelperServer", "JSONException while handling connectionInit: " + e10.toString());
            }
        } catch (SocketException e11) {
            Log.e("MagicLoginSocketHelperServer", "SocketException while transferring data: " + e11.toString());
        } catch (IOException e12) {
            Log.e("MagicLoginSocketHelperServer", "IOException while transferring data: " + e12.toString());
        }
    }
}
