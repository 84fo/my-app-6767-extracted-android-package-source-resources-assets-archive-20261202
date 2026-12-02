package p309nh;

import android.os.Handler;
import android.os.Message;
import com.google.mlkit.common.MlKitException;
import java.util.Iterator;
import java.util.Vector;
import p340ok.C9721q;

/* JADX INFO: renamed from: nh.d */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractHandlerC8719d extends Handler {

    /* JADX INFO: renamed from: a */
    public String f33213a;

    /* JADX INFO: renamed from: b */
    public int f33214b = 0;

    /* JADX INFO: renamed from: c */
    public Vector<a> f33215c = new Vector<>();

    /* JADX INFO: renamed from: nh.d$a */
    public interface a {
        void start();
    }

    public AbstractHandlerC8719d(String str) {
        this.f33213a = str;
    }

    /* JADX INFO: renamed from: a */
    public void m35724a(a aVar) {
        this.f33215c.add(aVar);
        this.f33214b++;
    }

    /* JADX INFO: renamed from: b */
    public abstract void mo9067b();

    /* JADX INFO: renamed from: c */
    public void m35725c() {
        Iterator<a> it = this.f33215c.iterator();
        while (it.hasNext()) {
            it.next().start();
        }
    }

    /* JADX INFO: renamed from: d */
    public void m35726d(String str) {
        sendMessage(obtainMessage(MlKitException.CODE_SCANNER_UNAVAILABLE, str));
    }

    /* JADX INFO: renamed from: e */
    public void m35727e() {
        sendMessage(obtainMessage(100));
    }

    @Override // android.os.Handler
    public void handleMessage(Message message) {
        int i10 = message.what;
        if (i10 == 100 && this.f33214b > 0) {
            C9721q.m38949i("rbx.execute", "MTCH.handleMessage() group:" + this.f33213a + " START size:" + this.f33214b);
            m35725c();
        } else if (i10 == 200) {
            this.f33214b--;
            C9721q.m38949i("rbx.execute", "MTCH.handleMessage() task:" + message.obj + " COMPLETE size:" + this.f33214b);
        }
        if (this.f33214b <= 0) {
            C9721q.m38949i("rbx.execute", "MTCH.handleMessage() group:" + this.f33213a + " complete");
            mo9067b();
        }
    }
}
