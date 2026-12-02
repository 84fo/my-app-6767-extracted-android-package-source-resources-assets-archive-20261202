package p192i8;

import android.content.Context;
import p098e8.C4099d;
import p098e8.InterfaceC4097b;
import p213j8.AbstractC6757f;
import p213j8.InterfaceC6775x;
import p241k8.InterfaceC6995d;
import p290m8.InterfaceC7899a;
import yt.InterfaceC13406a;

/* JADX INFO: renamed from: i8.i */
/* JADX INFO: loaded from: classes.dex */
public final class C6457i implements InterfaceC4097b<InterfaceC6775x> {

    /* JADX INFO: renamed from: a */
    public final InterfaceC13406a<Context> f25046a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC13406a<InterfaceC6995d> f25047b;

    /* JADX INFO: renamed from: c */
    public final InterfaceC13406a<AbstractC6757f> f25048c;

    /* JADX INFO: renamed from: d */
    public final InterfaceC13406a<InterfaceC7899a> f25049d;

    public C6457i(InterfaceC13406a<Context> interfaceC13406a, InterfaceC13406a<InterfaceC6995d> interfaceC13406a2, InterfaceC13406a<AbstractC6757f> interfaceC13406a3, InterfaceC13406a<InterfaceC7899a> interfaceC13406a4) {
        this.f25046a = interfaceC13406a;
        this.f25047b = interfaceC13406a2;
        this.f25048c = interfaceC13406a3;
        this.f25049d = interfaceC13406a4;
    }

    /* JADX INFO: renamed from: a */
    public static C6457i m27606a(InterfaceC13406a<Context> interfaceC13406a, InterfaceC13406a<InterfaceC6995d> interfaceC13406a2, InterfaceC13406a<AbstractC6757f> interfaceC13406a3, InterfaceC13406a<InterfaceC7899a> interfaceC13406a4) {
        return new C6457i(interfaceC13406a, interfaceC13406a2, interfaceC13406a3, interfaceC13406a4);
    }

    /* JADX INFO: renamed from: c */
    public static InterfaceC6775x m27607c(Context context, InterfaceC6995d interfaceC6995d, AbstractC6757f abstractC6757f, InterfaceC7899a interfaceC7899a) {
        return (InterfaceC6775x) C4099d.m20465c(AbstractC6456h.m27605a(context, interfaceC6995d, abstractC6757f, interfaceC7899a), "Cannot return null from a non-@Nullable @Provides method");
    }

    @Override // yt.InterfaceC13406a
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public InterfaceC6775x get() {
        return m27607c(this.f25046a.get(), this.f25047b.get(), this.f25048c.get(), this.f25049d.get());
    }
}
