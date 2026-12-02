package p527wa;

import android.content.Context;
import androidx.annotation.NonNull;
import com.google.android.gms.common.util.VisibleForTesting;
import com.google.android.gms.tasks.Task;
import com.google.firebase.appindexing.internal.Thing;
import nf.C8675g;
import p457tb.C11296m;
import p525w8.AbstractC12511b;
import p525w8.C12513d;
import p525w8.InterfaceC12516g;

/* JADX INFO: renamed from: wa.o0 */
/* JADX INFO: loaded from: classes.dex */
public final class C12550o0 extends AbstractC12511b {

    /* JADX INFO: renamed from: b */
    @VisibleForTesting
    public final ExecutorC12548n0 f45898b;

    public C12550o0(@NonNull Context context) {
        this.f45898b = new ExecutorC12548n0(new C12536h0(context));
    }

    @Override // p525w8.AbstractC12511b
    /* JADX INFO: renamed from: b */
    public final Task<Void> mo48079b(String... strArr) {
        return this.f45898b.m48109d(C8675g.m35612a(strArr));
    }

    @Override // p525w8.AbstractC12511b
    /* JADX INFO: renamed from: c */
    public final Task<Void> mo48080c() {
        return this.f45898b.m48109d(C8675g.m35610A3());
    }

    @Override // p525w8.AbstractC12511b
    /* JADX INFO: renamed from: d */
    public final Task<Void> mo48081d(InterfaceC12516g... interfaceC12516gArr) {
        Thing[] thingArr;
        if (interfaceC12516gArr == null) {
            thingArr = null;
        } else {
            try {
                int length = interfaceC12516gArr.length;
                Thing[] thingArr2 = new Thing[length];
                System.arraycopy(interfaceC12516gArr, 0, thingArr2, 0, length);
                thingArr = thingArr2;
            } catch (ArrayStoreException unused) {
                return C11296m.m44271e(new C12513d("Custom Indexable-objects are not allowed. Please use the 'Indexables'-class for creating the objects."));
            }
        }
        if (thingArr == null) {
            return C11296m.m44271e(new C12513d("Indexables cannot be null."));
        }
        return this.f45898b.m48109d(C8675g.m35611B3(thingArr));
    }
}
