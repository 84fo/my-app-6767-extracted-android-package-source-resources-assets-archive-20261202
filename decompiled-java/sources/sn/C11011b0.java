package sn;

import android.content.Context;
import androidx.camera.view.PreviewView;
import er.C4468c;
import p543wt.InterfaceC12702i;
import p599yn.InterfaceC13301a;

/* JADX INFO: renamed from: sn.b0 */
/* JADX INFO: loaded from: classes3.dex */
public final class C11011b0 {

    /* JADX INFO: renamed from: a */
    public final InterfaceC12702i<Context> f40751a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC12702i<InterfaceC13301a> f40752b;

    /* JADX INFO: renamed from: c */
    public final InterfaceC12702i<C4468c> f40753c;

    public C11011b0(InterfaceC12702i<Context> interfaceC12702i, InterfaceC12702i<InterfaceC13301a> interfaceC12702i2, InterfaceC12702i<C4468c> interfaceC12702i3) {
        this.f40751a = interfaceC12702i;
        this.f40752b = interfaceC12702i2;
        this.f40753c = interfaceC12702i3;
    }

    /* JADX INFO: renamed from: a */
    public static C11011b0 m43385a(InterfaceC12702i<Context> interfaceC12702i, InterfaceC12702i<InterfaceC13301a> interfaceC12702i2, InterfaceC12702i<C4468c> interfaceC12702i3) {
        return new C11011b0(interfaceC12702i, interfaceC12702i2, interfaceC12702i3);
    }

    /* JADX INFO: renamed from: c */
    public static C11008a0 m43386c(Context context, InterfaceC13301a interfaceC13301a, C4468c c4468c, C11056t c11056t, PreviewView previewView, InterfaceC11068z interfaceC11068z, boolean z10) {
        return new C11008a0(context, interfaceC13301a, c4468c, c11056t, previewView, interfaceC11068z, z10);
    }

    /* JADX INFO: renamed from: b */
    public C11008a0 m43387b(C11056t c11056t, PreviewView previewView, InterfaceC11068z interfaceC11068z, boolean z10) {
        return m43386c(this.f40751a.get(), this.f40752b.get(), this.f40753c.get(), c11056t, previewView, interfaceC11068z, z10);
    }
}
