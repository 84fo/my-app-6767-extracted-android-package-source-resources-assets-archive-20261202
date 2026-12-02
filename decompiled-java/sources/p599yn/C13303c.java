package p599yn;

import android.content.Context;
import p543wt.InterfaceC12697d;
import p543wt.InterfaceC12702i;

/* JADX INFO: renamed from: yn.c */
/* JADX INFO: loaded from: classes3.dex */
public final class C13303c implements InterfaceC12697d<C13302b> {

    /* JADX INFO: renamed from: a */
    public final InterfaceC12702i<Context> f48681a;

    public C13303c(InterfaceC12702i<Context> interfaceC12702i) {
        this.f48681a = interfaceC12702i;
    }

    /* JADX INFO: renamed from: a */
    public static C13303c m50825a(InterfaceC12702i<Context> interfaceC12702i) {
        return new C13303c(interfaceC12702i);
    }

    /* JADX INFO: renamed from: c */
    public static C13302b m50826c(Context context) {
        return new C13302b(context);
    }

    @Override // yt.InterfaceC13406a
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public C13302b get() {
        return m50826c(this.f48681a.get());
    }
}
