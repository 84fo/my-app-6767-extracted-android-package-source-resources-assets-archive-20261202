package p638kotlin.jvm.internal;

import java.util.List;
import p575xu.InterfaceC12969c;
import p575xu.InterfaceC12971e;
import p575xu.InterfaceC12972f;
import p575xu.InterfaceC12973g;
import p575xu.InterfaceC12974h;
import p575xu.InterfaceC12975i;
import p575xu.InterfaceC12976j;
import p575xu.InterfaceC12977k;
import p575xu.InterfaceC12979m;
import p638kotlin.reflect.KTypeProjection;

/* JADX INFO: renamed from: kotlin.jvm.internal.e0 */
/* JADX INFO: loaded from: classes2.dex */
public class C7254e0 {
    /* JADX INFO: renamed from: a */
    public InterfaceC12973g m30335a(C7263j c7263j) {
        return c7263j;
    }

    /* JADX INFO: renamed from: b */
    public InterfaceC12969c m30336b(Class cls) {
        return new C7255f(cls);
    }

    /* JADX INFO: renamed from: c */
    public InterfaceC12972f m30337c(Class cls, String str) {
        return new C7271q(cls, str);
    }

    /* JADX INFO: renamed from: d */
    public InterfaceC12974h m30338d(AbstractC7268n abstractC7268n) {
        return abstractC7268n;
    }

    /* JADX INFO: renamed from: e */
    public InterfaceC12975i m30339e(AbstractC7272r abstractC7272r) {
        return abstractC7272r;
    }

    /* JADX INFO: renamed from: f */
    public InterfaceC12976j m30340f(AbstractC7274t abstractC7274t) {
        return abstractC7274t;
    }

    /* JADX INFO: renamed from: g */
    public InterfaceC12977k m30341g(AbstractC7276v abstractC7276v) {
        return abstractC7276v;
    }

    /* JADX INFO: renamed from: h */
    public String m30342h(InterfaceC7261i interfaceC7261i) {
        String string = interfaceC7261i.getClass().getGenericInterfaces()[0].toString();
        return string.startsWith("kotlin.jvm.functions.") ? string.substring(21) : string;
    }

    /* JADX INFO: renamed from: i */
    public String m30343i(AbstractC7267m abstractC7267m) {
        return m30342h(abstractC7267m);
    }

    /* JADX INFO: renamed from: j */
    public InterfaceC12979m m30344j(InterfaceC12971e interfaceC12971e, List<KTypeProjection> list, boolean z10) {
        return new C7264j0(interfaceC12971e, list, z10);
    }
}
