package p291m9;

import android.os.Looper;
import androidx.annotation.NonNull;
import com.google.android.gms.common.api.internal.AbstractC1806a;
import p268l9.AbstractC7486g;
import p268l9.C7480a;
import p268l9.InterfaceC7495p;

/* JADX INFO: renamed from: m9.o0 */
/* JADX INFO: loaded from: classes.dex */
public final class C7949o0 extends C7913c0 {

    /* JADX INFO: renamed from: c */
    public final AbstractC7486g f29981c;

    public C7949o0(AbstractC7486g abstractC7486g) {
        super("Method is not supported by connectionless client. APIs supporting connectionless client must not call this method.");
        this.f29981c = abstractC7486g;
    }

    @Override // p268l9.AbstractC7487h
    /* JADX INFO: renamed from: a */
    public final <A extends C7480a.b, T extends AbstractC1806a<? extends InterfaceC7495p, A>> T mo31226a(@NonNull T t8) {
        return (T) this.f29981c.m31206C(t8);
    }

    @Override // p268l9.AbstractC7487h
    /* JADX INFO: renamed from: c */
    public final Looper mo31227c() {
        return this.f29981c.m31212I();
    }
}
