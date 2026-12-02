package sn;

import androidx.camera.view.PreviewView;
import p543wt.C12698e;
import p543wt.InterfaceC12702i;

/* JADX INFO: renamed from: sn.c0 */
/* JADX INFO: loaded from: classes3.dex */
public final class C11014c0 implements C11008a0.a {

    /* JADX INFO: renamed from: a */
    public final C11011b0 f40767a;

    public C11014c0(C11011b0 c11011b0) {
        this.f40767a = c11011b0;
    }

    /* JADX INFO: renamed from: b */
    public static InterfaceC12702i<C11008a0.a> m43398b(C11011b0 c11011b0) {
        return C12698e.m48403a(new C11014c0(c11011b0));
    }

    @Override // sn.C11008a0.a
    /* JADX INFO: renamed from: a */
    public C11008a0 mo43381a(C11056t c11056t, PreviewView previewView, InterfaceC11068z interfaceC11068z, boolean z10) {
        return this.f40767a.m43387b(c11056t, previewView, interfaceC11068z, z10);
    }
}
