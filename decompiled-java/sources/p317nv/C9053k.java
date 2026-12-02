package p317nv;

import com.github.luben.zstd.BuildConfig;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import mv.C8422y;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p202iu.C6676c;
import p634zt.C13951s;
import p638kotlin.Metadata;
import p638kotlin.Pair;
import p638kotlin.collections.C7214m;
import p638kotlin.collections.C7220p;
import p638kotlin.collections.C7229u;
import p638kotlin.jvm.internal.C7249c;
import p638kotlin.jvm.internal.Intrinsics;
import p638kotlin.text.C7318x;
import p638kotlin.text.CharsKt;
import p638kotlin.text.StringsKt;

/* JADX INFO: renamed from: nv.k */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m29991d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010(\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\u0011\n\u0002\b\u0011\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\f\n\u0002\b\u0006\u001a\u001b\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u001b\u0010\u0006\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\u0006\u0010\u0005\u001a!\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00030\b*\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u0003H\u0000¢\u0006\u0004\b\t\u0010\n\u001a%\u0010\r\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\f0\u000b*\u00020\u0000H\u0000¢\u0006\u0004\b\r\u0010\u000e\u001a\u0013\u0010\u0010\u001a\u00020\u000f*\u00020\u0000H\u0000¢\u0006\u0004\b\u0010\u0010\u0011\u001a\u001d\u0010\u0015\u001a\u00020\u0014*\u00020\u00002\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0000¢\u0006\u0004\b\u0015\u0010\u0016\u001a\u0013\u0010\u0017\u001a\u00020\u0001*\u00020\u0000H\u0000¢\u0006\u0004\b\u0017\u0010\u0018\u001a\u0013\u0010\u0019\u001a\u00020\u0003*\u00020\u0000H\u0000¢\u0006\u0004\b\u0019\u0010\u001a\u001a'\u0010\u001d\u001a\u0004\u0018\u00010\u00032\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00030\u001b2\u0006\u0010\u0007\u001a\u00020\u0003H\u0000¢\u0006\u0004\b\u001d\u0010\u001e\u001a#\u0010 \u001a\u00020\u000f*\u00020\u000f2\u0006\u0010\u0007\u001a\u00020\u00032\u0006\u0010\u001f\u001a\u00020\u0003H\u0000¢\u0006\u0004\b \u0010!\u001a\u001b\u0010#\u001a\u00020\u000f*\u00020\u000f2\u0006\u0010\"\u001a\u00020\u0000H\u0000¢\u0006\u0004\b#\u0010$\u001a#\u0010%\u001a\u00020\u000f*\u00020\u000f2\u0006\u0010\u0007\u001a\u00020\u00032\u0006\u0010\u001f\u001a\u00020\u0003H\u0000¢\u0006\u0004\b%\u0010!\u001a\u001b\u0010&\u001a\u00020\u000f*\u00020\u000f2\u0006\u0010\u0007\u001a\u00020\u0003H\u0000¢\u0006\u0004\b&\u0010'\u001a#\u0010(\u001a\u00020\u000f*\u00020\u000f2\u0006\u0010\u0007\u001a\u00020\u00032\u0006\u0010\u001f\u001a\u00020\u0003H\u0000¢\u0006\u0004\b(\u0010!\u001a\u001d\u0010)\u001a\u0004\u0018\u00010\u0003*\u00020\u000f2\u0006\u0010\u0007\u001a\u00020\u0003H\u0000¢\u0006\u0004\b)\u0010*\u001a\u0013\u0010+\u001a\u00020\u0000*\u00020\u000fH\u0000¢\u0006\u0004\b+\u0010,\u001a\u0017\u0010.\u001a\u00020-2\u0006\u0010\u0007\u001a\u00020\u0003H\u0000¢\u0006\u0004\b.\u0010/\u001a\u001f\u00100\u001a\u00020-2\u0006\u0010\u001f\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u0003H\u0000¢\u0006\u0004\b0\u00101\u001a\u0013\u00103\u001a\u00020\u0003*\u000202H\u0002¢\u0006\u0004\b3\u00104\u001a#\u00106\u001a\u00020\u00002\u0012\u00105\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00030\u001b\"\u00020\u0003H\u0000¢\u0006\u0004\b6\u00107¨\u00068"}, m29992d2 = {"Lmv/y;", BuildConfig.FLAVOR, "index", BuildConfig.FLAVOR, "l", "(Lmv/y;I)Ljava/lang/String;", "q", "name", BuildConfig.FLAVOR, "r", "(Lmv/y;Ljava/lang/String;)Ljava/util/List;", BuildConfig.FLAVOR, "Lkotlin/Pair;", "k", "(Lmv/y;)Ljava/util/Iterator;", "Lmv/y$a;", "m", "(Lmv/y;)Lmv/y$a;", BuildConfig.FLAVOR, "other", BuildConfig.FLAVOR, "f", "(Lmv/y;Ljava/lang/Object;)Z", "h", "(Lmv/y;)I", "p", "(Lmv/y;)Ljava/lang/String;", BuildConfig.FLAVOR, "namesAndValues", "i", "([Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "value", "b", "(Lmv/y$a;Ljava/lang/String;Ljava/lang/String;)Lmv/y$a;", "headers", "c", "(Lmv/y$a;Lmv/y;)Lmv/y$a;", "d", "n", "(Lmv/y$a;Ljava/lang/String;)Lmv/y$a;", "o", "g", "(Lmv/y$a;Ljava/lang/String;)Ljava/lang/String;", "e", "(Lmv/y$a;)Lmv/y;", BuildConfig.FLAVOR, "s", "(Ljava/lang/String;)V", "t", "(Ljava/lang/String;Ljava/lang/String;)V", BuildConfig.FLAVOR, "a", "(C)Ljava/lang/String;", "inputNamesAndValues", "j", "([Ljava/lang/String;)Lmv/y;", "okhttp"}, m29993k = 2, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C9053k {
    /* JADX INFO: renamed from: a */
    public static final String m36953a(char c10) {
        String string = Integer.toString(c10, CharsKt.checkRadix(16));
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        if (string.length() >= 2) {
            return string;
        }
        return '0' + string;
    }

    @NotNull
    /* JADX INFO: renamed from: b */
    public static final C8422y.a m36954b(@NotNull C8422y.a aVar, @NotNull String name, @NotNull String value) {
        Intrinsics.checkNotNullParameter(aVar, "<this>");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(value, "value");
        m36971s(name);
        m36972t(value, name);
        m36956d(aVar, name, value);
        return aVar;
    }

    @NotNull
    /* JADX INFO: renamed from: c */
    public static final C8422y.a m36955c(@NotNull C8422y.a aVar, @NotNull C8422y headers) {
        Intrinsics.checkNotNullParameter(aVar, "<this>");
        Intrinsics.checkNotNullParameter(headers, "headers");
        int size = headers.size();
        for (int i10 = 0; i10 < size; i10++) {
            m36956d(aVar, headers.m34574c(i10), headers.m34577g(i10));
        }
        return aVar;
    }

    @NotNull
    /* JADX INFO: renamed from: d */
    public static final C8422y.a m36956d(@NotNull C8422y.a aVar, @NotNull String name, @NotNull String value) {
        Intrinsics.checkNotNullParameter(aVar, "<this>");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(value, "value");
        aVar.m34586h().add(name);
        aVar.m34586h().add(StringsKt.m30509n1(value).toString());
        return aVar;
    }

    @NotNull
    /* JADX INFO: renamed from: e */
    public static final C8422y m36957e(@NotNull C8422y.a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "<this>");
        return new C8422y((String[]) aVar.m34586h().toArray(new String[0]));
    }

    /* JADX INFO: renamed from: f */
    public static final boolean m36958f(@NotNull C8422y c8422y, @Nullable Object obj) {
        Intrinsics.checkNotNullParameter(c8422y, "<this>");
        return (obj instanceof C8422y) && Arrays.equals(c8422y.getNamesAndValues(), ((C8422y) obj).getNamesAndValues());
    }

    @Nullable
    /* JADX INFO: renamed from: g */
    public static final String m36959g(@NotNull C8422y.a aVar, @NotNull String name) {
        Intrinsics.checkNotNullParameter(aVar, "<this>");
        Intrinsics.checkNotNullParameter(name, "name");
        int size = aVar.m34586h().size() - 2;
        int iM28205c = C6676c.m28205c(size, 0, -2);
        if (iM28205c > size) {
            return null;
        }
        while (!C7318x.m30622E(name, aVar.m34586h().get(size), true)) {
            if (size == iM28205c) {
                return null;
            }
            size -= 2;
        }
        return aVar.m34586h().get(size + 1);
    }

    /* JADX INFO: renamed from: h */
    public static final int m36960h(@NotNull C8422y c8422y) {
        Intrinsics.checkNotNullParameter(c8422y, "<this>");
        return Arrays.hashCode(c8422y.getNamesAndValues());
    }

    @Nullable
    /* JADX INFO: renamed from: i */
    public static final String m36961i(@NotNull String[] namesAndValues, @NotNull String name) {
        Intrinsics.checkNotNullParameter(namesAndValues, "namesAndValues");
        Intrinsics.checkNotNullParameter(name, "name");
        int length = namesAndValues.length - 2;
        int iM28205c = C6676c.m28205c(length, 0, -2);
        if (iM28205c > length) {
            return null;
        }
        while (!C7318x.m30622E(name, namesAndValues[length], true)) {
            if (length == iM28205c) {
                return null;
            }
            length -= 2;
        }
        return namesAndValues[length + 1];
    }

    @NotNull
    /* JADX INFO: renamed from: j */
    public static final C8422y m36962j(@NotNull String... inputNamesAndValues) {
        Intrinsics.checkNotNullParameter(inputNamesAndValues, "inputNamesAndValues");
        if (inputNamesAndValues.length % 2 != 0) {
            throw new IllegalArgumentException("Expected alternating header names and values");
        }
        String[] strArr = (String[]) Arrays.copyOf(inputNamesAndValues, inputNamesAndValues.length);
        int length = strArr.length;
        int i10 = 0;
        for (int i11 = 0; i11 < length; i11++) {
            if (strArr[i11] == null) {
                throw new IllegalArgumentException("Headers cannot be null");
            }
            strArr[i11] = StringsKt.m30509n1(inputNamesAndValues[i11]).toString();
        }
        int iM28205c = C6676c.m28205c(0, strArr.length - 1, 2);
        if (iM28205c >= 0) {
            while (true) {
                String str = strArr[i10];
                String str2 = strArr[i10 + 1];
                m36971s(str);
                m36972t(str2, str);
                if (i10 == iM28205c) {
                    break;
                }
                i10 += 2;
            }
        }
        return new C8422y(strArr);
    }

    @NotNull
    /* JADX INFO: renamed from: k */
    public static final Iterator<Pair<String, String>> m36963k(@NotNull C8422y c8422y) {
        Intrinsics.checkNotNullParameter(c8422y, "<this>");
        int size = c8422y.size();
        Pair[] pairArr = new Pair[size];
        for (int i10 = 0; i10 < size; i10++) {
            pairArr[i10] = C13951s.m52708a(c8422y.m34574c(i10), c8422y.m34577g(i10));
        }
        return C7249c.m30320a(pairArr);
    }

    @NotNull
    /* JADX INFO: renamed from: l */
    public static final String m36964l(@NotNull C8422y c8422y, int i10) {
        Intrinsics.checkNotNullParameter(c8422y, "<this>");
        String str = (String) C7214m.m30169O(c8422y.getNamesAndValues(), i10 * 2);
        if (str != null) {
            return str;
        }
        throw new IndexOutOfBoundsException("name[" + i10 + ']');
    }

    @NotNull
    /* JADX INFO: renamed from: m */
    public static final C8422y.a m36965m(@NotNull C8422y c8422y) {
        Intrinsics.checkNotNullParameter(c8422y, "<this>");
        C8422y.a aVar = new C8422y.a();
        C7229u.m30243A(aVar.m34586h(), c8422y.getNamesAndValues());
        return aVar;
    }

    @NotNull
    /* JADX INFO: renamed from: n */
    public static final C8422y.a m36966n(@NotNull C8422y.a aVar, @NotNull String name) {
        Intrinsics.checkNotNullParameter(aVar, "<this>");
        Intrinsics.checkNotNullParameter(name, "name");
        int i10 = 0;
        while (i10 < aVar.m34586h().size()) {
            if (C7318x.m30622E(name, aVar.m34586h().get(i10), true)) {
                aVar.m34586h().remove(i10);
                aVar.m34586h().remove(i10);
                i10 -= 2;
            }
            i10 += 2;
        }
        return aVar;
    }

    @NotNull
    /* JADX INFO: renamed from: o */
    public static final C8422y.a m36967o(@NotNull C8422y.a aVar, @NotNull String name, @NotNull String value) {
        Intrinsics.checkNotNullParameter(aVar, "<this>");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(value, "value");
        m36971s(name);
        m36972t(value, name);
        aVar.m34587i(name);
        m36956d(aVar, name, value);
        return aVar;
    }

    @NotNull
    /* JADX INFO: renamed from: p */
    public static final String m36968p(@NotNull C8422y c8422y) {
        Intrinsics.checkNotNullParameter(c8422y, "<this>");
        StringBuilder sb2 = new StringBuilder();
        int size = c8422y.size();
        for (int i10 = 0; i10 < size; i10++) {
            String strM34574c = c8422y.m34574c(i10);
            String strM34577g = c8422y.m34577g(i10);
            sb2.append(strM34574c);
            sb2.append(": ");
            if (C9056n.m37017y(strM34574c)) {
                strM34577g = "██";
            }
            sb2.append(strM34577g);
            sb2.append("\n");
        }
        return sb2.toString();
    }

    @NotNull
    /* JADX INFO: renamed from: q */
    public static final String m36969q(@NotNull C8422y c8422y, int i10) {
        Intrinsics.checkNotNullParameter(c8422y, "<this>");
        String str = (String) C7214m.m30169O(c8422y.getNamesAndValues(), (i10 * 2) + 1);
        if (str != null) {
            return str;
        }
        throw new IndexOutOfBoundsException("value[" + i10 + ']');
    }

    @NotNull
    /* JADX INFO: renamed from: r */
    public static final List<String> m36970r(@NotNull C8422y c8422y, @NotNull String name) {
        Intrinsics.checkNotNullParameter(c8422y, "<this>");
        Intrinsics.checkNotNullParameter(name, "name");
        int size = c8422y.size();
        List<String> listUnmodifiableList = null;
        ArrayList arrayList = null;
        for (int i10 = 0; i10 < size; i10++) {
            if (C7318x.m30622E(name, c8422y.m34574c(i10), true)) {
                if (arrayList == null) {
                    arrayList = new ArrayList(2);
                }
                arrayList.add(c8422y.m34577g(i10));
            }
        }
        if (arrayList != null) {
            listUnmodifiableList = Collections.unmodifiableList(arrayList);
            Intrinsics.checkNotNullExpressionValue(listUnmodifiableList, "unmodifiableList(...)");
        }
        return listUnmodifiableList == null ? C7220p.m30215k() : listUnmodifiableList;
    }

    /* JADX INFO: renamed from: s */
    public static final void m36971s(@NotNull String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        if (name.length() <= 0) {
            throw new IllegalArgumentException("name is empty");
        }
        int length = name.length();
        for (int i10 = 0; i10 < length; i10++) {
            char cCharAt = name.charAt(i10);
            if ('!' > cCharAt || cCharAt >= 127) {
                throw new IllegalArgumentException(("Unexpected char 0x" + m36953a(cCharAt) + " at " + i10 + " in header name: " + name).toString());
            }
        }
    }

    /* JADX INFO: renamed from: t */
    public static final void m36972t(@NotNull String value, @NotNull String name) {
        Intrinsics.checkNotNullParameter(value, "value");
        Intrinsics.checkNotNullParameter(name, "name");
        int length = value.length();
        for (int i10 = 0; i10 < length; i10++) {
            char cCharAt = value.charAt(i10);
            if (cCharAt != '\t' && (' ' > cCharAt || cCharAt >= 127)) {
                StringBuilder sb2 = new StringBuilder();
                sb2.append("Unexpected char 0x");
                sb2.append(m36953a(cCharAt));
                sb2.append(" at ");
                sb2.append(i10);
                sb2.append(" in ");
                sb2.append(name);
                sb2.append(" value");
                sb2.append(C9056n.m37017y(name) ? BuildConfig.FLAVOR : ": " + value);
                throw new IllegalArgumentException(sb2.toString().toString());
            }
        }
    }
}
