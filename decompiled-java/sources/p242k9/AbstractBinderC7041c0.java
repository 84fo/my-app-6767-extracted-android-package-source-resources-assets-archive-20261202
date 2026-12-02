package p242k9;

import java.lang.ref.WeakReference;

/* JADX INFO: renamed from: k9.c0 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractBinderC7041c0 extends AbstractBinderC7077z {

    /* JADX INFO: renamed from: c */
    public static final WeakReference f27711c = new WeakReference(null);

    /* JADX INFO: renamed from: b */
    public WeakReference f27712b;

    public AbstractBinderC7041c0(byte[] bArr) {
        super(bArr);
        this.f27712b = f27711c;
    }

    @Override // p242k9.AbstractBinderC7077z
    /* JADX INFO: renamed from: t2 */
    public final byte[] mo29523t2() {
        byte[] bArrMo29532v2;
        synchronized (this) {
            try {
                bArrMo29532v2 = (byte[]) this.f27712b.get();
                if (bArrMo29532v2 == null) {
                    bArrMo29532v2 = mo29532v2();
                    this.f27712b = new WeakReference(bArrMo29532v2);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return bArrMo29532v2;
    }

    /* JADX INFO: renamed from: v2 */
    public abstract byte[] mo29532v2();
}
