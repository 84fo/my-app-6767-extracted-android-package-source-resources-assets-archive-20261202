package sn;

import p543wt.C12696c;
import p543wt.C12701h;
import p543wt.InterfaceC12697d;
import p543wt.InterfaceC12702i;
import p599yn.C13302b;
import p599yn.InterfaceC13301a;
import tt.InterfaceC11562a;

/* JADX INFO: renamed from: sn.o */
/* JADX INFO: loaded from: classes3.dex */
public final class C11046o implements InterfaceC12697d<InterfaceC13301a> {

    /* JADX INFO: renamed from: a */
    public final C11044n f40880a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC12702i<C13302b> f40881b;

    public C11046o(C11044n c11044n, InterfaceC12702i<C13302b> interfaceC12702i) {
        this.f40880a = c11044n;
        this.f40881b = interfaceC12702i;
    }

    /* JADX INFO: renamed from: a */
    public static InterfaceC13301a m43497a(C11044n c11044n, InterfaceC11562a<C13302b> interfaceC11562a) {
        return (InterfaceC13301a) C12701h.m48415e(c11044n.m43494a(interfaceC11562a));
    }

    /* JADX INFO: renamed from: b */
    public static C11046o m43498b(C11044n c11044n, InterfaceC12702i<C13302b> interfaceC12702i) {
        return new C11046o(c11044n, interfaceC12702i);
    }

    @Override // yt.InterfaceC13406a
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public InterfaceC13301a get() {
        return m43497a(this.f40880a, C12696c.m48399b(this.f40881b));
    }
}
