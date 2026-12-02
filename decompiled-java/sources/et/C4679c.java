package et;

import com.github.luben.zstd.BuildConfig;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p255kt.C7378a;
import p255kt.C7380c;
import p255kt.C7381d;
import p634zt.C13946n;
import p634zt.C13947o;
import p638kotlin.Metadata;
import p638kotlin.collections.CollectionsKt;
import p638kotlin.jvm.internal.Intrinsics;
import rs.InterfaceC10822b;

/* JADX INFO: renamed from: et.c */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m29991d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\b\n\u0002\b\u0011\bÀ\u0002\u0018\u00002\u00020\u00012\u00020\u0002B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J#\u0010\t\u001a\u00020\b2\b\u0010\u0006\u001a\u0004\u0018\u00010\u00052\b\u0010\u0007\u001a\u0004\u0018\u00010\u0005H\u0016¢\u0006\u0004\b\t\u0010\nJ+\u0010\u000f\u001a\u00020\b*\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u000b2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u001b\u0010\u0011\u001a\u00020\b*\u00020\b2\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J%\u0010\u0013\u001a\u0004\u0018\u00010\b*\u00020\b2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0013\u0010\u0014J#\u0010\u0015\u001a\u00020\b*\u00020\b2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0015\u0010\u0014J#\u0010\u0016\u001a\u00020\b*\u00020\b2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0016\u0010\u0014J#\u0010\u0017\u001a\u00020\b*\u00020\b2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0017\u0010\u0014J\u001b\u0010\u0018\u001a\u00020\f*\u00020\b2\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u001b\u0010\u001b\u001a\u00020\f*\u00020\f2\u0006\u0010\u001a\u001a\u00020\fH\u0002¢\u0006\u0004\b\u001b\u0010\u001c¨\u0006\u001d"}, m29992d2 = {"Let/c;", "Lrs/b;", "Let/b;", "<init>", "()V", BuildConfig.FLAVOR, "expression", "data", BuildConfig.FLAVOR, "g", "(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/String;", BuildConfig.FLAVOR, BuildConfig.FLAVOR, "startIndex", "charsCount", "n", "(Ljava/util/List;II)Ljava/lang/String;", "m", "(Ljava/lang/String;I)Ljava/lang/String;", "h", "(Ljava/lang/String;II)Ljava/lang/String;", "k", "i", "j", "e", "(Ljava/lang/String;I)I", "sourceStringLength", "f", "(II)I", "core_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C4679c implements InterfaceC10822b, InterfaceC4678b {

    /* JADX INFO: renamed from: a */
    @NotNull
    public static final C4679c f18880a = new C4679c();

    @Override // et.InterfaceC4678b
    @NotNull
    /* JADX INFO: renamed from: a */
    public List<String> mo22235a(@Nullable Object obj) {
        return super.mo22235a(obj);
    }

    /* JADX INFO: renamed from: e */
    public final int m22239e(String str, int i10) {
        Integer numValueOf = Integer.valueOf(str.length() + i10);
        if (numValueOf.intValue() < 0) {
            numValueOf = null;
        }
        if (numValueOf != null) {
            return numValueOf.intValue();
        }
        return 0;
    }

    /* JADX INFO: renamed from: f */
    public final int m22240f(int i10, int i11) {
        Integer numValueOf = Integer.valueOf(i10);
        if (numValueOf.intValue() > i11) {
            numValueOf = null;
        }
        return numValueOf != null ? numValueOf.intValue() : i11;
    }

    @Override // rs.InterfaceC10822b
    @NotNull
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public String mo7639l(@Nullable Object expression, @Nullable Object data) {
        List<? extends Object> listM30855c = C7378a.m30855c(expression);
        return f18880a.m22247n(listM30855c, C7381d.m30866b(String.valueOf(C7380c.m30863b(listM30855c))), C7381d.m30866b(String.valueOf(C7380c.m30864c(listM30855c))));
    }

    /* JADX INFO: renamed from: h */
    public final String m22242h(String str, int i10, int i11) {
        if (i10 >= 0 && i11 > 0) {
            return m22245k(str, i10, i11);
        }
        if (i10 >= 0 && i11 < 0) {
            String strSubstring = str.substring(i10, str.length() + i11);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            return strSubstring;
        }
        if (i10 < 0 && i11 < 0) {
            return m22243i(str, i10, i11);
        }
        if (i10 >= 0 || i11 <= 0) {
            return null;
        }
        return m22244j(str, i10, i11);
    }

    /* JADX INFO: renamed from: i */
    public final String m22243i(String str, int i10, int i11) {
        String strSubstring = str.substring(m22239e(str, i10), m22240f(str.length() + i11, str.length()));
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        return strSubstring;
    }

    /* JADX INFO: renamed from: j */
    public final String m22244j(String str, int i10, int i11) {
        int iM22239e = m22239e(str, i10);
        String strSubstring = str.substring(iM22239e, m22240f(i11 + iM22239e, str.length()));
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        return strSubstring;
    }

    /* JADX INFO: renamed from: k */
    public final String m22245k(String str, int i10, int i11) {
        String strSubstring = str.substring(i10, m22240f(i11 + i10, str.length()));
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        return strSubstring;
    }

    /* JADX INFO: renamed from: m */
    public final String m22246m(String str, int i10) {
        if (i10 >= 0) {
            String strSubstring = str.substring(i10);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            return strSubstring;
        }
        if (Math.abs(i10) > str.length()) {
            return str;
        }
        String strSubstring2 = str.substring(str.length() + i10);
        Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
        return strSubstring2;
    }

    /* JADX INFO: renamed from: n */
    public final String m22247n(List<? extends Object> list, int i10, int i11) {
        Object objM52691b;
        String strM0 = CollectionsKt.m30042m0(mo22235a(CollectionsKt.firstOrNull(list)), ",", null, null, 0, null, null, 62, null);
        try {
            C13946n.Companion companion = C13946n.INSTANCE;
            if (list.size() == 2) {
                strM0 = f18880a.m22246m(strM0, i10);
            } else if (list.size() > 2) {
                strM0 = f18880a.m22242h(strM0, i10, i11);
            }
            objM52691b = C13946n.m52691b(strM0);
        } catch (Throwable th2) {
            C13946n.Companion companion2 = C13946n.INSTANCE;
            objM52691b = C13946n.m52691b(C13947o.m52700a(th2));
        }
        if (C13946n.m52696g(objM52691b)) {
            objM52691b = null;
        }
        String str = (String) objM52691b;
        return str == null ? BuildConfig.FLAVOR : str;
    }
}
