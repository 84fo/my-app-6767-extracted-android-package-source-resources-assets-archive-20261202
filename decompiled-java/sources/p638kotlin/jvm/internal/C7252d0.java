package p638kotlin.jvm.internal;

import com.github.luben.zstd.BuildConfig;
import java.util.Collections;
import p575xu.InterfaceC12969c;
import p575xu.InterfaceC12972f;
import p575xu.InterfaceC12973g;
import p575xu.InterfaceC12974h;
import p575xu.InterfaceC12975i;
import p575xu.InterfaceC12976j;
import p575xu.InterfaceC12977k;
import p575xu.InterfaceC12979m;
import p638kotlin.reflect.KTypeProjection;

/* JADX INFO: renamed from: kotlin.jvm.internal.d0 */
/* JADX INFO: loaded from: classes2.dex */
public class C7252d0 {

    /* JADX INFO: renamed from: a */
    public static final C7254e0 f28158a;

    /* JADX INFO: renamed from: b */
    public static final InterfaceC12969c[] f28159b;

    static {
        C7254e0 c7254e0 = null;
        try {
            c7254e0 = (C7254e0) Class.forName("kotlin.reflect.jvm.internal.ReflectionFactoryImpl").newInstance();
        } catch (ClassCastException | ClassNotFoundException | IllegalAccessException | InstantiationException unused) {
        }
        if (c7254e0 == null) {
            c7254e0 = new C7254e0();
        }
        f28158a = c7254e0;
        f28159b = new InterfaceC12969c[0];
    }

    /* JADX INFO: renamed from: a */
    public static InterfaceC12973g m30322a(C7263j c7263j) {
        return f28158a.m30335a(c7263j);
    }

    /* JADX INFO: renamed from: b */
    public static InterfaceC12969c m30323b(Class cls) {
        return f28158a.m30336b(cls);
    }

    /* JADX INFO: renamed from: c */
    public static InterfaceC12972f m30324c(Class cls) {
        return f28158a.m30337c(cls, BuildConfig.FLAVOR);
    }

    /* JADX INFO: renamed from: d */
    public static InterfaceC12974h m30325d(AbstractC7268n abstractC7268n) {
        return f28158a.m30338d(abstractC7268n);
    }

    /* JADX INFO: renamed from: e */
    public static InterfaceC12979m m30326e(Class cls) {
        return f28158a.m30344j(m30323b(cls), Collections.EMPTY_LIST, true);
    }

    /* JADX INFO: renamed from: f */
    public static InterfaceC12975i m30327f(AbstractC7272r abstractC7272r) {
        return f28158a.m30339e(abstractC7272r);
    }

    /* JADX INFO: renamed from: g */
    public static InterfaceC12976j m30328g(AbstractC7274t abstractC7274t) {
        return f28158a.m30340f(abstractC7274t);
    }

    /* JADX INFO: renamed from: h */
    public static InterfaceC12977k m30329h(AbstractC7276v abstractC7276v) {
        return f28158a.m30341g(abstractC7276v);
    }

    /* JADX INFO: renamed from: i */
    public static String m30330i(InterfaceC7261i interfaceC7261i) {
        return f28158a.m30342h(interfaceC7261i);
    }

    /* JADX INFO: renamed from: j */
    public static String m30331j(AbstractC7267m abstractC7267m) {
        return f28158a.m30343i(abstractC7267m);
    }

    /* JADX INFO: renamed from: k */
    public static InterfaceC12979m m30332k(Class cls) {
        return f28158a.m30344j(m30323b(cls), Collections.EMPTY_LIST, false);
    }

    /* JADX INFO: renamed from: l */
    public static InterfaceC12979m m30333l(Class cls, KTypeProjection kTypeProjection) {
        return f28158a.m30344j(m30323b(cls), Collections.singletonList(kTypeProjection), false);
    }
}
