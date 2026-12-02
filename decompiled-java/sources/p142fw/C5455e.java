package p142fw;

import com.github.luben.zstd.BuildConfig;
import java.io.EOFException;
import java.util.ArrayList;
import org.jetbrains.annotations.NotNull;
import p115ew.C4717b0;
import p115ew.C4722e;
import p115ew.C4728h;
import p638kotlin.Metadata;
import p638kotlin.Unit;
import p638kotlin.collections.C7229u;
import p638kotlin.collections.CollectionsKt;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: fw.e */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m29991d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0005\n\u0002\b\u0015\u001a\u0013\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u0002¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0013\u0010\u0005\u001a\u00020\u0004*\u00020\u0000H\u0002¢\u0006\u0004\b\u0005\u0010\u0006\u001a#\u0010\t\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u00002\u0006\u0010\b\u001a\u00020\u0004H\u0000¢\u0006\u0004\b\t\u0010\n\u001a\u001b\u0010\f\u001a\u00020\u0000*\u00020\u000b2\u0006\u0010\b\u001a\u00020\u0004H\u0000¢\u0006\u0004\b\f\u0010\r\u001a\u001b\u0010\u000f\u001a\u00020\u0000*\u00020\u000e2\u0006\u0010\b\u001a\u00020\u0004H\u0000¢\u0006\u0004\b\u000f\u0010\u0010\u001a\u0013\u0010\u0012\u001a\u00020\u0011*\u00020\u000bH\u0002¢\u0006\u0004\b\u0012\u0010\u0013\u001a\u0013\u0010\u0015\u001a\u00020\u0011*\u00020\u0014H\u0002¢\u0006\u0004\b\u0015\u0010\u0016\u001a\u001b\u0010\u0018\u001a\u00020\u0004*\u00020\u000e2\u0006\u0010\u0017\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0018\u0010\u0019\"\u0014\u0010\u001c\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001b\"\u0014\u0010\u001e\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001b\"\u0014\u0010 \u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010\u001b\"\u0014\u0010\"\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\u001b\"\u0014\u0010$\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010\u001b\"\u0018\u0010&\u001a\u00020\u0001*\u00020\u00008BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b%\u0010\u0003\"\u001a\u0010\u0017\u001a\u0004\u0018\u00010\u0011*\u00020\u00008BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b'\u0010(¨\u0006)"}, m29992d2 = {"Lew/b0;", BuildConfig.FLAVOR, "o", "(Lew/b0;)I", BuildConfig.FLAVOR, "n", "(Lew/b0;)Z", "child", "normalize", "j", "(Lew/b0;Lew/b0;Z)Lew/b0;", BuildConfig.FLAVOR, "k", "(Ljava/lang/String;Z)Lew/b0;", "Lew/e;", "q", "(Lew/e;Z)Lew/b0;", "Lew/h;", "s", "(Ljava/lang/String;)Lew/h;", BuildConfig.FLAVOR, "r", "(B)Lew/h;", "slash", "p", "(Lew/e;Lew/h;)Z", "a", "Lew/h;", "SLASH", "b", "BACKSLASH", "c", "ANY_SLASH", "d", "DOT", "e", "DOT_DOT", "l", "indexOfLastSlash", "m", "(Lew/b0;)Lew/h;", "okio"}, m29993k = 2, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C5455e {

    /* JADX INFO: renamed from: a */
    @NotNull
    public static final C4728h f21364a;

    /* JADX INFO: renamed from: b */
    @NotNull
    public static final C4728h f21365b;

    /* JADX INFO: renamed from: c */
    @NotNull
    public static final C4728h f21366c;

    /* JADX INFO: renamed from: d */
    @NotNull
    public static final C4728h f21367d;

    /* JADX INFO: renamed from: e */
    @NotNull
    public static final C4728h f21368e;

    static {
        C4728h.Companion companion = C4728h.INSTANCE;
        f21364a = companion.m22478d("/");
        f21365b = companion.m22478d("\\");
        f21366c = companion.m22478d("/\\");
        f21367d = companion.m22478d(".");
        f21368e = companion.m22478d("..");
    }

    @NotNull
    /* JADX INFO: renamed from: j */
    public static final C4717b0 m24878j(@NotNull C4717b0 c4717b0, @NotNull C4717b0 child, boolean z10) {
        Intrinsics.checkNotNullParameter(c4717b0, "<this>");
        Intrinsics.checkNotNullParameter(child, "child");
        if (child.isAbsolute() || child.m22318s() != null) {
            return child;
        }
        C4728h c4728hM24881m = m24881m(c4717b0);
        if (c4728hM24881m == null && (c4728hM24881m = m24881m(child)) == null) {
            c4728hM24881m = m24887s(C4717b0.f18984c);
        }
        C4722e c4722e = new C4722e();
        c4722e.mo22425z1(c4717b0.getBytes());
        if (c4722e.getSize() > 0) {
            c4722e.mo22425z1(c4728hM24881m);
        }
        c4722e.mo22425z1(child.getBytes());
        return m24885q(c4722e, z10);
    }

    @NotNull
    /* JADX INFO: renamed from: k */
    public static final C4717b0 m24879k(@NotNull String str, boolean z10) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        return m24885q(new C4722e().mo22363D0(str), z10);
    }

    /* JADX INFO: renamed from: l */
    public static final int m24880l(C4717b0 c4717b0) {
        int iM22438A = C4728h.m22438A(c4717b0.getBytes(), f21364a, 0, 2, null);
        return iM22438A != -1 ? iM22438A : C4728h.m22438A(c4717b0.getBytes(), f21365b, 0, 2, null);
    }

    /* JADX INFO: renamed from: m */
    public static final C4728h m24881m(C4717b0 c4717b0) {
        C4728h bytes = c4717b0.getBytes();
        C4728h c4728h = f21364a;
        if (C4728h.m22442v(bytes, c4728h, 0, 2, null) != -1) {
            return c4728h;
        }
        C4728h bytes2 = c4717b0.getBytes();
        C4728h c4728h2 = f21365b;
        if (C4728h.m22442v(bytes2, c4728h2, 0, 2, null) != -1) {
            return c4728h2;
        }
        return null;
    }

    /* JADX INFO: renamed from: n */
    public static final boolean m24882n(C4717b0 c4717b0) {
        return c4717b0.getBytes().m22461h(f21368e) && (c4717b0.getBytes().m22450I() == 2 || c4717b0.getBytes().mo22444C(c4717b0.getBytes().m22450I() + (-3), f21364a, 0, 1) || c4717b0.getBytes().mo22444C(c4717b0.getBytes().m22450I() + (-3), f21365b, 0, 1));
    }

    /* JADX INFO: renamed from: o */
    public static final int m24883o(C4717b0 c4717b0) {
        if (c4717b0.getBytes().m22450I() == 0) {
            return -1;
        }
        if (c4717b0.getBytes().m22462k(0) == 47) {
            return 1;
        }
        if (c4717b0.getBytes().m22462k(0) == 92) {
            if (c4717b0.getBytes().m22450I() <= 2 || c4717b0.getBytes().m22462k(1) != 92) {
                return 1;
            }
            int iM22468s = c4717b0.getBytes().m22468s(f21365b, 2);
            return iM22468s == -1 ? c4717b0.getBytes().m22450I() : iM22468s;
        }
        if (c4717b0.getBytes().m22450I() > 2 && c4717b0.getBytes().m22462k(1) == 58 && c4717b0.getBytes().m22462k(2) == 92) {
            char cM22462k = (char) c4717b0.getBytes().m22462k(0);
            if ('a' <= cM22462k && cM22462k < '{') {
                return 3;
            }
            if ('A' <= cM22462k && cM22462k < '[') {
                return 3;
            }
        }
        return -1;
    }

    /* JADX INFO: renamed from: p */
    public static final boolean m24884p(C4722e c4722e, C4728h c4728h) {
        if (!Intrinsics.m30301c(c4728h, f21365b) || c4722e.getSize() < 2 || c4722e.m22409o(1L) != 58) {
            return false;
        }
        char cM22409o = (char) c4722e.m22409o(0L);
        if ('a' > cM22409o || cM22409o >= '{') {
            return 'A' <= cM22409o && cM22409o < '[';
        }
        return true;
    }

    @NotNull
    /* JADX INFO: renamed from: q */
    public static final C4717b0 m24885q(@NotNull C4722e c4722e, boolean z10) throws EOFException {
        C4728h c4728h;
        C4728h c4728hMo22376M1;
        Intrinsics.checkNotNullParameter(c4722e, "<this>");
        C4722e c4722e2 = new C4722e();
        C4728h c4728hM24886r = null;
        int i10 = 0;
        while (true) {
            if (!c4722e.mo22380V1(0L, f21364a)) {
                c4728h = f21365b;
                if (!c4722e.mo22380V1(0L, c4728h)) {
                    break;
                }
            }
            byte b = c4722e.readByte();
            if (c4728hM24886r == null) {
                c4728hM24886r = m24886r(b);
            }
            i10++;
        }
        boolean z11 = i10 >= 2 && Intrinsics.m30301c(c4728hM24886r, c4728h);
        if (z11) {
            Intrinsics.checkNotNull(c4728hM24886r);
            c4722e2.mo22425z1(c4728hM24886r);
            c4722e2.mo22425z1(c4728hM24886r);
        } else if (i10 > 0) {
            Intrinsics.checkNotNull(c4728hM24886r);
            c4722e2.mo22425z1(c4728hM24886r);
        } else {
            long jMo22361B2 = c4722e.mo22361B2(f21366c);
            if (c4728hM24886r == null) {
                c4728hM24886r = jMo22361B2 == -1 ? m24887s(C4717b0.f18984c) : m24886r(c4722e.m22409o(jMo22361B2));
            }
            if (m24884p(c4722e, c4728hM24886r)) {
                if (jMo22361B2 == 2) {
                    c4722e2.mo22294R2(c4722e, 3L);
                } else {
                    c4722e2.mo22294R2(c4722e, 2L);
                }
            }
            Unit unit = Unit.f28062a;
        }
        boolean z12 = c4722e2.getSize() > 0;
        ArrayList arrayList = new ArrayList();
        while (!c4722e.mo22391c2()) {
            long jMo22361B3 = c4722e.mo22361B2(f21366c);
            if (jMo22361B3 == -1) {
                c4728hMo22376M1 = c4722e.mo22371J2();
            } else {
                c4728hMo22376M1 = c4722e.mo22376M1(jMo22361B3);
                c4722e.readByte();
            }
            C4728h c4728h2 = f21368e;
            if (Intrinsics.m30301c(c4728hMo22376M1, c4728h2)) {
                if (!z12 || !arrayList.isEmpty()) {
                    if (!z10 || (!z12 && (arrayList.isEmpty() || Intrinsics.m30301c(CollectionsKt.m30044o0(arrayList), c4728h2)))) {
                        arrayList.add(c4728hMo22376M1);
                    } else if (!z11 || arrayList.size() != 1) {
                        C7229u.m30251I(arrayList);
                    }
                }
            } else if (!Intrinsics.m30301c(c4728hMo22376M1, f21367d) && !Intrinsics.m30301c(c4728hMo22376M1, C4728h.f19031e)) {
                arrayList.add(c4728hMo22376M1);
            }
        }
        int size = arrayList.size();
        for (int i11 = 0; i11 < size; i11++) {
            if (i11 > 0) {
                c4722e2.mo22425z1(c4728hM24886r);
            }
            c4722e2.mo22425z1((C4728h) arrayList.get(i11));
        }
        if (c4722e2.getSize() == 0) {
            c4722e2.mo22425z1(f21367d);
        }
        return new C4717b0(c4722e2.mo22371J2());
    }

    /* JADX INFO: renamed from: r */
    public static final C4728h m24886r(byte b) {
        if (b == 47) {
            return f21364a;
        }
        if (b == 92) {
            return f21365b;
        }
        throw new IllegalArgumentException("not a directory separator: " + ((int) b));
    }

    /* JADX INFO: renamed from: s */
    public static final C4728h m24887s(String str) {
        if (Intrinsics.m30301c(str, "/")) {
            return f21364a;
        }
        if (Intrinsics.m30301c(str, "\\")) {
            return f21365b;
        }
        throw new IllegalArgumentException("not a directory separator: " + str);
    }
}
