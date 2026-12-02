package ca;

import android.app.PendingIntent;
import android.content.Context;
import androidx.annotation.NonNull;
import com.google.android.gms.tasks.Task;
import p072da.C3667r;
import p128fb.C5112s4;
import p128fb.C5118t4;
import p128fb.C5136w4;
import p268l9.AbstractC7486g;
import p268l9.C7480a;
import p291m9.AbstractC7966u;
import p291m9.C7905a;
import p291m9.InterfaceC7954q;
import p457tb.C11292k;

/* JADX INFO: renamed from: ca.a */
/* JADX INFO: loaded from: classes.dex */
public class C1518a extends AbstractC7486g<C7480a.d.c> {

    /* JADX INFO: renamed from: k */
    public static final C7480a.g f6406k;

    /* JADX INFO: renamed from: l */
    public static final C7480a f6407l;

    static {
        C7480a.g gVar = new C7480a.g();
        f6406k = gVar;
        f6407l = new C7480a("Fido.FIDO2_API", new C5112s4(), gVar);
    }

    @Deprecated
    public C1518a(@NonNull Context context) {
        super(context, (C7480a<C7480a.d.c>) f6407l, C7480a.d.f28683Oo, new C7905a());
    }

    @NonNull
    /* JADX INFO: renamed from: P */
    public Task<PendingIntent> m8237P(@NonNull final C3667r c3667r) {
        return m31222z(AbstractC7966u.m32592c().m32598b(new InterfaceC7954q() { // from class: ca.b
            /* JADX WARN: Multi-variable type inference failed */
            @Override // p291m9.InterfaceC7954q
            public final void accept(Object obj, Object obj2) {
                ((C5136w4) ((C5118t4) obj).getService()).m24035t2(new BinderC1520c(this.f6408a, (C11292k) obj2), c3667r);
            }
        }).m32601e(5407).m32597a());
    }
}
