package sv;

import com.github.luben.zstd.BuildConfig;
import java.io.EOFException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import mv.C8401h0;
import mv.C8402i;
import mv.C8411n;
import mv.C8422y;
import mv.C8423z;
import mv.InterfaceC8412o;
import okhttp3.internal.platform.C9733c;
import org.jetbrains.annotations.NotNull;
import p115ew.C4722e;
import p115ew.C4728h;
import p317nv.C9056n;
import p317nv.C9059q;
import p638kotlin.Metadata;
import p638kotlin.collections.C7211k0;
import p638kotlin.jvm.internal.Intrinsics;
import p638kotlin.text.C7318x;

/* JADX INFO: renamed from: sv.e */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m29991d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010!\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0005\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u001f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0005\u0010\u0006\u001a!\u0010\u000b\u001a\u00020\n*\u00020\u00072\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00040\bH\u0002¢\u0006\u0004\b\u000b\u0010\f\u001a\u0013\u0010\u000e\u001a\u00020\r*\u00020\u0007H\u0002¢\u0006\u0004\b\u000e\u0010\u000f\u001a\u001b\u0010\u0012\u001a\u00020\r*\u00020\u00072\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0012\u0010\u0013\u001a\u0015\u0010\u0014\u001a\u0004\u0018\u00010\u0001*\u00020\u0007H\u0002¢\u0006\u0004\b\u0014\u0010\u0015\u001a\u0015\u0010\u0016\u001a\u0004\u0018\u00010\u0001*\u00020\u0007H\u0002¢\u0006\u0004\b\u0016\u0010\u0015\u001a!\u0010\u001b\u001a\u00020\n*\u00020\u00172\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001a\u001a\u00020\u0000¢\u0006\u0004\b\u001b\u0010\u001c\u001a\u0011\u0010\u001e\u001a\u00020\r*\u00020\u001d¢\u0006\u0004\b\u001e\u0010\u001f\"\u0014\u0010\"\u001a\u00020 8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010!\"\u0014\u0010#\u001a\u00020 8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010!¨\u0006$"}, m29992d2 = {"Lmv/y;", BuildConfig.FLAVOR, "headerName", BuildConfig.FLAVOR, "Lmv/i;", "a", "(Lmv/y;Ljava/lang/String;)Ljava/util/List;", "Lew/e;", BuildConfig.FLAVOR, "result", BuildConfig.FLAVOR, "c", "(Lew/e;Ljava/util/List;)V", BuildConfig.FLAVOR, "g", "(Lew/e;)Z", BuildConfig.FLAVOR, "prefix", "h", "(Lew/e;B)Z", "d", "(Lew/e;)Ljava/lang/String;", "e", "Lmv/o;", "Lmv/z;", "url", "headers", "f", "(Lmv/o;Lmv/z;Lmv/y;)V", "Lmv/h0;", "b", "(Lmv/h0;)Z", "Lew/h;", "Lew/h;", "QUOTED_STRING_DELIMITERS", "TOKEN_DELIMITERS", "okhttp"}, m29993k = 2, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C11124e {

    /* JADX INFO: renamed from: a */
    @NotNull
    public static final C4728h f41186a;

    /* JADX INFO: renamed from: b */
    @NotNull
    public static final C4728h f41187b;

    static {
        C4728h.Companion companion = C4728h.INSTANCE;
        f41186a = companion.m22478d("\"\\");
        f41187b = companion.m22478d("\t ,=");
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public static final List<C8402i> m43779a(@NotNull C8422y c8422y, @NotNull String headerName) {
        Intrinsics.checkNotNullParameter(c8422y, "<this>");
        Intrinsics.checkNotNullParameter(headerName, "headerName");
        ArrayList arrayList = new ArrayList();
        int size = c8422y.size();
        for (int i10 = 0; i10 < size; i10++) {
            if (C7318x.m30622E(headerName, c8422y.m34574c(i10), true)) {
                try {
                    m43781c(new C4722e().mo22363D0(c8422y.m34577g(i10)), arrayList);
                } catch (EOFException e10) {
                    C9733c.INSTANCE.m39027e().mo39007m("Unable to parse challenge", 5, e10);
                }
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: b */
    public static final boolean m43780b(@NotNull C8401h0 c8401h0) {
        Intrinsics.checkNotNullParameter(c8401h0, "<this>");
        if (Intrinsics.m30301c(c8401h0.getRequest().getMethod(), "HEAD")) {
            return false;
        }
        int code = c8401h0.getCode();
        return (((code >= 100 && code < 200) || code == 204 || code == 304) && C9059q.m37029k(c8401h0) == -1 && !C7318x.m30622E("chunked", C8401h0.m34436n(c8401h0, "Transfer-Encoding", null, 2, null), true)) ? false : true;
    }

    /* JADX WARN: Code duplicated, block: B:27:0x0085  */
    /* JADX WARN: Code duplicated, block: B:35:0x0098  */
    /* JADX WARN: Code duplicated, block: B:36:0x009d  */
    /* JADX WARN: Code duplicated, block: B:59:0x00bc A[EDGE_INSN: B:59:0x00bc->B:48:0x00bc BREAK  A[LOOP:2: B:22:0x0073->B:47:0x00ba], SYNTHETIC] */
    /* JADX INFO: renamed from: c */
    public static final void m43781c(C4722e c4722e, List<C8402i> list) throws EOFException {
        String strM43783e;
        while (true) {
            String strM43783e2 = null;
            while (true) {
                if (strM43783e2 == null) {
                    m43785g(c4722e);
                    strM43783e2 = m43783e(c4722e);
                    if (strM43783e2 == null) {
                        return;
                    }
                }
                boolean zM43785g = m43785g(c4722e);
                String strM43783e3 = m43783e(c4722e);
                if (strM43783e3 == null) {
                    if (c4722e.mo22391c2()) {
                        list.add(new C8402i(strM43783e2, C7211k0.m30117j()));
                        return;
                    }
                    return;
                }
                int iM36986B = C9056n.m36986B(c4722e, (byte) 61);
                boolean zM43785g2 = m43785g(c4722e);
                if (zM43785g || !(zM43785g2 || c4722e.mo22391c2())) {
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    int iM36986B2 = iM36986B + C9056n.m36986B(c4722e, (byte) 61);
                    while (true) {
                        if (strM43783e3 != null) {
                            if (iM36986B2 != 0) {
                                break;
                                break;
                            }
                            if (iM36986B2 <= 1) {
                                return;
                            }
                            if (m43786h(c4722e, (byte) 34)) {
                                strM43783e = m43782d(c4722e);
                            } else {
                                strM43783e = m43783e(c4722e);
                            }
                            if (strM43783e != null) {
                                return;
                            }
                            if (m43785g(c4722e)) {
                            }
                            strM43783e3 = null;
                        } else {
                            strM43783e3 = m43783e(c4722e);
                            if (!m43785g(c4722e)) {
                                iM36986B2 = C9056n.m36986B(c4722e, (byte) 61);
                                if (iM36986B2 != 0) {
                                    break;
                                }
                                if (iM36986B2 <= 1 || m43785g(c4722e)) {
                                    return;
                                }
                                if (m43786h(c4722e, (byte) 34)) {
                                    strM43783e = m43782d(c4722e);
                                } else {
                                    strM43783e = m43783e(c4722e);
                                }
                                if (strM43783e != null || ((String) linkedHashMap.put(strM43783e3, strM43783e)) != null) {
                                    return;
                                }
                                if (m43785g(c4722e) && !c4722e.mo22391c2()) {
                                    return;
                                } else {
                                    strM43783e3 = null;
                                }
                            } else {
                                break;
                            }
                        }
                    }
                    list.add(new C8402i(strM43783e2, linkedHashMap));
                    strM43783e2 = strM43783e3;
                } else {
                    Map mapSingletonMap = Collections.singletonMap(null, strM43783e3 + C7318x.m30627J("=", iM36986B));
                    Intrinsics.checkNotNullExpressionValue(mapSingletonMap, "singletonMap(...)");
                    list.add(new C8402i(strM43783e2, mapSingletonMap));
                }
            }
        }
    }

    /* JADX INFO: renamed from: d */
    public static final String m43782d(C4722e c4722e) throws EOFException {
        if (c4722e.readByte() != 34) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        C4722e c4722e2 = new C4722e();
        while (true) {
            long jMo22361B2 = c4722e.mo22361B2(f41186a);
            if (jMo22361B2 == -1) {
                return null;
            }
            if (c4722e.m22409o(jMo22361B2) == 34) {
                c4722e2.mo22294R2(c4722e, jMo22361B2);
                c4722e.readByte();
                return c4722e2.mo22381V2();
            }
            if (c4722e.getSize() == jMo22361B2 + 1) {
                return null;
            }
            c4722e2.mo22294R2(c4722e, jMo22361B2);
            c4722e.readByte();
            c4722e2.mo22294R2(c4722e, 1L);
        }
    }

    /* JADX INFO: renamed from: e */
    public static final String m43783e(C4722e c4722e) {
        long jMo22361B2 = c4722e.mo22361B2(f41187b);
        if (jMo22361B2 == -1) {
            jMo22361B2 = c4722e.getSize();
        }
        if (jMo22361B2 != 0) {
            return c4722e.mo22367G1(jMo22361B2);
        }
        return null;
    }

    /* JADX INFO: renamed from: f */
    public static final void m43784f(@NotNull InterfaceC8412o interfaceC8412o, @NotNull C8423z url, @NotNull C8422y headers) {
        Intrinsics.checkNotNullParameter(interfaceC8412o, "<this>");
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(headers, "headers");
        if (interfaceC8412o == InterfaceC8412o.f32159b) {
            return;
        }
        List<C8411n> listM34537e = C8411n.INSTANCE.m34537e(url, headers);
        if (listM34537e.isEmpty()) {
            return;
        }
        interfaceC8412o.mo19807a(url, listM34537e);
    }

    /* JADX INFO: renamed from: g */
    public static final boolean m43785g(C4722e c4722e) throws EOFException {
        boolean z10 = false;
        while (!c4722e.mo22391c2()) {
            byte bM22409o = c4722e.m22409o(0L);
            if (bM22409o != 44) {
                if (bM22409o != 32 && bM22409o != 9) {
                    break;
                }
                c4722e.readByte();
            } else {
                c4722e.readByte();
                z10 = true;
            }
        }
        return z10;
    }

    /* JADX INFO: renamed from: h */
    public static final boolean m43786h(C4722e c4722e, byte b) {
        return !c4722e.mo22391c2() && c4722e.m22409o(0L) == b;
    }
}
