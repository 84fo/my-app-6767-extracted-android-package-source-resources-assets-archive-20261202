package p638kotlin.text;

import com.github.luben.zstd.BuildConfig;
import java.util.ArrayList;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import p605yu.C13422p;
import p638kotlin.Metadata;
import p638kotlin.collections.C7220p;
import p638kotlin.collections.C7222q;
import p638kotlin.collections.CollectionsKt;
import p638kotlin.jvm.functions.Function1;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: kotlin.text.r */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m29991d1 = {"\u0000\u0018\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u001d\u0010\u0002\u001a\u00020\u0000*\u00020\u00002\b\b\u0002\u0010\u0001\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\u0002\u0010\u0003\u001a%\u0010\u0005\u001a\u00020\u0000*\u00020\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u00002\b\b\u0002\u0010\u0001\u001a\u00020\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u0013\u0010\u0007\u001a\u00020\u0000*\u00020\u0000H\u0007¢\u0006\u0004\b\u0007\u0010\b\u001a\u001b\u0010\t\u001a\u00020\u0000*\u00020\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u0000¢\u0006\u0004\b\t\u0010\u0003\u001a\u001b\u0010\u000b\u001a\u00020\u0000*\u00020\u00002\b\b\u0002\u0010\n\u001a\u00020\u0000¢\u0006\u0004\b\u000b\u0010\u0003\u001a\u0013\u0010\r\u001a\u00020\f*\u00020\u0000H\u0002¢\u0006\u0004\b\r\u0010\u000e\u001a#\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00000\u000f2\u0006\u0010\n\u001a\u00020\u0000H\u0002¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, m29992d2 = {BuildConfig.FLAVOR, "marginPrefix", "o", "(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "newIndent", "m", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "n", "(Ljava/lang/String;)Ljava/lang/String;", "l", "indent", "i", BuildConfig.FLAVOR, "h", "(Ljava/lang/String;)I", "Lkotlin/Function1;", "e", "(Ljava/lang/String;)Lkotlin/jvm/functions/Function1;", "kotlin-stdlib"}, m29993k = 5, m29994mv = {2, 2, 0}, m29996xi = 49, m29997xs = "kotlin/text/StringsKt")
public class C7312r extends C7308n {
    /* JADX INFO: renamed from: e */
    public static final Function1<String, String> m30604e(final String str) {
        return str.length() == 0 ? new Function1() { // from class: kotlin.text.o
            @Override // p638kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C7312r.m30605f((String) obj);
            }
        } : new Function1() { // from class: kotlin.text.p
            @Override // p638kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C7312r.m30606g(str, (String) obj);
            }
        };
    }

    /* JADX INFO: renamed from: f */
    public static final String m30605f(String line) {
        Intrinsics.checkNotNullParameter(line, "line");
        return line;
    }

    /* JADX INFO: renamed from: g */
    public static final String m30606g(String str, String line) {
        Intrinsics.checkNotNullParameter(line, "line");
        return str + line;
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0019  */
    /* JADX WARN: Code duplicated, block: B:13:0x001e A[RETURN] */
    /* JADX INFO: renamed from: h */
    public static final int m30607h(String str) {
        int length = str.length();
        int i10 = 0;
        while (i10 < length) {
            if (!CharsKt__CharJVMKt.m30428c(str.charAt(i10))) {
                if (i10 == -1) {
                    return str.length();
                }
                return i10;
            }
            i10++;
        }
        i10 = -1;
        if (i10 == -1) {
            return str.length();
        }
        return i10;
    }

    @NotNull
    /* JADX INFO: renamed from: i */
    public static final String m30608i(@NotNull String str, @NotNull final String indent) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        Intrinsics.checkNotNullParameter(indent, "indent");
        return C13422p.m51129w(C13422p.m51130x(StringsKt__StringsKt.m30520v0(str), new Function1() { // from class: kotlin.text.q
            @Override // p638kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C7312r.m30610k(indent, (String) obj);
            }
        }), "\n", null, null, 0, null, null, 62, null);
    }

    /* JADX INFO: renamed from: j */
    public static /* synthetic */ String m30609j(String str, String str2, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str2 = "    ";
        }
        return m30608i(str, str2);
    }

    /* JADX INFO: renamed from: k */
    public static final String m30610k(String str, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        if (StringsKt__StringsKt.m30512p0(it)) {
            return it.length() < str.length() ? str : it;
        }
        return str + it;
    }

    @NotNull
    /* JADX INFO: renamed from: l */
    public static final String m30611l(@NotNull String str, @NotNull String newIndent) {
        String strInvoke;
        Intrinsics.checkNotNullParameter(str, "<this>");
        Intrinsics.checkNotNullParameter(newIndent, "newIndent");
        List<String> listM30521w0 = StringsKt__StringsKt.m30521w0(str);
        ArrayList arrayList = new ArrayList();
        for (Object obj : listM30521w0) {
            if (!StringsKt__StringsKt.m30512p0((String) obj)) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(C7222q.m30228u(arrayList, 10));
        int size = arrayList.size();
        int i10 = 0;
        int i11 = 0;
        while (i11 < size) {
            Object obj2 = arrayList.get(i11);
            i11++;
            arrayList2.add(Integer.valueOf(m30607h((String) obj2)));
        }
        Integer num = (Integer) CollectionsKt.m30048s0(arrayList2);
        int iIntValue = num != null ? num.intValue() : 0;
        int length = str.length() + (newIndent.length() * listM30521w0.size());
        Function1<String, String> function1M30604e = m30604e(newIndent);
        int iM30217m = C7220p.m30217m(listM30521w0);
        ArrayList arrayList3 = new ArrayList();
        for (Object obj3 : listM30521w0) {
            int i12 = i10 + 1;
            if (i10 < 0) {
                C7220p.m30224t();
            }
            String str2 = (String) obj3;
            if ((i10 == 0 || i10 == iM30217m) && StringsKt__StringsKt.m30512p0(str2)) {
                str2 = null;
            } else {
                String strM30538s1 = C7297c0.m30538s1(str2, iIntValue);
                if (strM30538s1 != null && (strInvoke = function1M30604e.invoke(strM30538s1)) != null) {
                    str2 = strInvoke;
                }
            }
            if (str2 != null) {
                arrayList3.add(str2);
            }
            i10 = i12;
        }
        return ((StringBuilder) CollectionsKt.m30040k0(arrayList3, new StringBuilder(length), "\n", null, null, 0, null, null, 124, null)).toString();
    }

    @NotNull
    /* JADX INFO: renamed from: m */
    public static final String m30612m(@NotNull String str, @NotNull String newIndent, @NotNull String marginPrefix) {
        String str2;
        String strInvoke;
        Intrinsics.checkNotNullParameter(str, "<this>");
        Intrinsics.checkNotNullParameter(newIndent, "newIndent");
        Intrinsics.checkNotNullParameter(marginPrefix, "marginPrefix");
        if (StringsKt__StringsKt.m30512p0(marginPrefix)) {
            throw new IllegalArgumentException("marginPrefix must be non-blank string.");
        }
        List<String> listM30521w0 = StringsKt__StringsKt.m30521w0(str);
        int length = str.length() + (newIndent.length() * listM30521w0.size());
        Function1<String, String> function1M30604e = m30604e(newIndent);
        int iM30217m = C7220p.m30217m(listM30521w0);
        ArrayList arrayList = new ArrayList();
        int i10 = 0;
        for (Object obj : listM30521w0) {
            int i11 = i10 + 1;
            if (i10 < 0) {
                C7220p.m30224t();
            }
            String str3 = (String) obj;
            String strSubstring = null;
            if ((i10 == 0 || i10 == iM30217m) && StringsKt__StringsKt.m30512p0(str3)) {
                str2 = marginPrefix;
                str3 = null;
            } else {
                int length2 = str3.length();
                int i12 = 0;
                while (true) {
                    if (i12 >= length2) {
                        i12 = -1;
                        break;
                    }
                    if (!CharsKt__CharJVMKt.m30428c(str3.charAt(i12))) {
                        break;
                    }
                    i12++;
                }
                if (i12 == -1) {
                    str2 = marginPrefix;
                } else {
                    int i13 = i12;
                    str2 = marginPrefix;
                    if (C7318x.m30636S(str3, str2, i13, false, 4, null)) {
                        int length3 = str2.length() + i13;
                        Intrinsics.m30302d(str3, "null cannot be cast to non-null type java.lang.String");
                        strSubstring = str3.substring(length3);
                        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                    }
                }
                if (strSubstring != null && (strInvoke = function1M30604e.invoke(strSubstring)) != null) {
                    str3 = strInvoke;
                }
            }
            if (str3 != null) {
                arrayList.add(str3);
            }
            i10 = i11;
            marginPrefix = str2;
        }
        return ((StringBuilder) CollectionsKt.m30040k0(arrayList, new StringBuilder(length), "\n", null, null, 0, null, null, 124, null)).toString();
    }

    @NotNull
    /* JADX INFO: renamed from: n */
    public static String m30613n(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        return m30611l(str, BuildConfig.FLAVOR);
    }

    @NotNull
    /* JADX INFO: renamed from: o */
    public static final String m30614o(@NotNull String str, @NotNull String marginPrefix) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        Intrinsics.checkNotNullParameter(marginPrefix, "marginPrefix");
        return m30612m(str, BuildConfig.FLAVOR, marginPrefix);
    }

    /* JADX INFO: renamed from: p */
    public static /* synthetic */ String m30615p(String str, String str2, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str2 = "|";
        }
        return m30614o(str, str2);
    }
}
