package p329o9;

import android.util.Log;
import java.util.Objects;

/* JADX INFO: renamed from: o9.f1 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC9140f1 {

    /* JADX INFO: renamed from: a */
    public Object f34847a;

    /* JADX INFO: renamed from: b */
    public boolean f34848b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ AbstractC9132d f34849c;

    public AbstractC9140f1(AbstractC9132d abstractC9132d, Object obj) {
        Objects.requireNonNull(abstractC9132d);
        this.f34849c = abstractC9132d;
        this.f34847a = obj;
        this.f34848b = false;
    }

    /* JADX INFO: renamed from: a */
    public abstract void mo37430a(Object obj);

    /* JADX INFO: renamed from: b */
    public final void m37431b() {
        Object obj;
        synchronized (this) {
            try {
                obj = this.f34847a;
                if (this.f34848b) {
                    String string = toString();
                    StringBuilder sb2 = new StringBuilder(string.length() + 47);
                    sb2.append("Callback proxy ");
                    sb2.append(string);
                    sb2.append(" being reused. This is not safe.");
                    Log.w("GmsClient", sb2.toString());
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        if (obj != null) {
            mo37430a(obj);
        }
        synchronized (this) {
            this.f34848b = true;
        }
        m37432c();
    }

    /* JADX INFO: renamed from: c */
    public final void m37432c() {
        m37433d();
        AbstractC9132d abstractC9132d = this.f34849c;
        synchronized (abstractC9132d.zzj()) {
            abstractC9132d.zzj().remove(this);
        }
    }

    /* JADX INFO: renamed from: d */
    public final void m37433d() {
        synchronized (this) {
            this.f34847a = null;
        }
    }
}
