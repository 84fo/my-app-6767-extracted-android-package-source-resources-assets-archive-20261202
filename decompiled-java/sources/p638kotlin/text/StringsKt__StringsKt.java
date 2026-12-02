package p638kotlin.text;

import com.github.luben.zstd.BuildConfig;
import com.withpersona.sdk2.inquiry.network.dto.InquiryField;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p605yu.C13422p;
import p634zt.C13951s;
import p638kotlin.Metadata;
import p638kotlin.Pair;
import p638kotlin.collections.C7212l;
import p638kotlin.collections.C7214m;
import p638kotlin.collections.C7218o;
import p638kotlin.collections.C7222q;
import p638kotlin.collections.CollectionsKt;
import p638kotlin.jvm.functions.Function1;
import p638kotlin.jvm.functions.Function2;
import p638kotlin.jvm.internal.Intrinsics;
import p638kotlin.ranges.C7282a;
import p638kotlin.ranges.C7285d;
import p638kotlin.ranges.IntRange;
import p638kotlin.sequences.Sequence;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m29991d1 = {"\u0000^\n\u0002\u0010\u000e\n\u0002\u0010\u0019\n\u0002\u0010\f\n\u0002\b\u0005\n\u0002\u0010\r\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b,\n\u0002\u0010\u001e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0014\u001a\u001d\u0010\u0004\u001a\u00020\u0000*\u00020\u00002\n\u0010\u0003\u001a\u00020\u0001\"\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u001d\u0010\u0006\u001a\u00020\u0000*\u00020\u00002\n\u0010\u0003\u001a\u00020\u0001\"\u00020\u0002¢\u0006\u0004\b\u0006\u0010\u0005\u001a\u001d\u0010\u0007\u001a\u00020\u0000*\u00020\u00002\n\u0010\u0003\u001a\u00020\u0001\"\u00020\u0002¢\u0006\u0004\b\u0007\u0010\u0005\u001a\u0011\u0010\t\u001a\u00020\b*\u00020\b¢\u0006\u0004\b\t\u0010\n\u001a#\u0010\u000e\u001a\u00020\b*\u00020\b2\u0006\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010\r\u001a\u00020\u0002¢\u0006\u0004\b\u000e\u0010\u000f\u001a#\u0010\u0010\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010\r\u001a\u00020\u0002¢\u0006\u0004\b\u0010\u0010\u0011\u001a\u0011\u0010\u0013\u001a\u00020\u0012*\u00020\b¢\u0006\u0004\b\u0013\u0010\u0014\u001a\u0019\u0010\u0017\u001a\u00020\u0000*\u00020\b2\u0006\u0010\u0016\u001a\u00020\u0015¢\u0006\u0004\b\u0017\u0010\u0018\u001a#\u0010\u001b\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0019\u001a\u00020\u00022\b\b\u0002\u0010\u001a\u001a\u00020\u0000¢\u0006\u0004\b\u001b\u0010\u001c\u001a#\u0010\u001d\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0019\u001a\u00020\u00002\b\b\u0002\u0010\u001a\u001a\u00020\u0000¢\u0006\u0004\b\u001d\u0010\u001e\u001a#\u0010\u001f\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0019\u001a\u00020\u00022\b\b\u0002\u0010\u001a\u001a\u00020\u0000¢\u0006\u0004\b\u001f\u0010\u001c\u001a#\u0010 \u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0019\u001a\u00020\u00002\b\b\u0002\u0010\u001a\u001a\u00020\u0000¢\u0006\u0004\b \u0010\u001e\u001a#\u0010!\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0019\u001a\u00020\u00022\b\b\u0002\u0010\u001a\u001a\u00020\u0000¢\u0006\u0004\b!\u0010\u001c\u001a#\u0010\"\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0019\u001a\u00020\u00002\b\b\u0002\u0010\u001a\u001a\u00020\u0000¢\u0006\u0004\b\"\u0010\u001e\u001a#\u0010#\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0019\u001a\u00020\u00022\b\b\u0002\u0010\u001a\u001a\u00020\u0000¢\u0006\u0004\b#\u0010\u001c\u001a#\u0010$\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0019\u001a\u00020\u00002\b\b\u0002\u0010\u001a\u001a\u00020\u0000¢\u0006\u0004\b$\u0010\u001e\u001a)\u0010(\u001a\u00020\b*\u00020\b2\u0006\u0010%\u001a\u00020\u000b2\u0006\u0010&\u001a\u00020\u000b2\u0006\u0010'\u001a\u00020\b¢\u0006\u0004\b(\u0010)\u001a\u0019\u0010+\u001a\u00020\u0000*\u00020\u00002\u0006\u0010*\u001a\u00020\b¢\u0006\u0004\b+\u0010,\u001a\u0019\u0010.\u001a\u00020\u0000*\u00020\u00002\u0006\u0010-\u001a\u00020\b¢\u0006\u0004\b.\u0010,\u001a;\u00103\u001a\u00020\u0012*\u00020\b2\u0006\u0010/\u001a\u00020\u000b2\u0006\u00100\u001a\u00020\b2\u0006\u00101\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u00102\u001a\u00020\u0012H\u0000¢\u0006\u0004\b3\u00104\u001a#\u00106\u001a\u00020\u0012*\u00020\b2\u0006\u00105\u001a\u00020\u00022\b\b\u0002\u00102\u001a\u00020\u0012¢\u0006\u0004\b6\u00107\u001a#\u00108\u001a\u00020\u0012*\u00020\b2\u0006\u00105\u001a\u00020\u00022\b\b\u0002\u00102\u001a\u00020\u0012¢\u0006\u0004\b8\u00107\u001a#\u00109\u001a\u00020\u0012*\u00020\b2\u0006\u0010*\u001a\u00020\b2\b\b\u0002\u00102\u001a\u00020\u0012¢\u0006\u0004\b9\u0010:\u001a#\u0010;\u001a\u00020\u0012*\u00020\b2\u0006\u0010-\u001a\u00020\b2\b\b\u0002\u00102\u001a\u00020\u0012¢\u0006\u0004\b;\u0010:\u001a-\u0010<\u001a\u00020\u000b*\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00012\b\b\u0002\u0010%\u001a\u00020\u000b2\b\b\u0002\u00102\u001a\u00020\u0012¢\u0006\u0004\b<\u0010=\u001a-\u0010>\u001a\u00020\u000b*\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00012\b\b\u0002\u0010%\u001a\u00020\u000b2\b\b\u0002\u00102\u001a\u00020\u0012¢\u0006\u0004\b>\u0010=\u001a=\u0010@\u001a\u00020\u000b*\u00020\b2\u0006\u00100\u001a\u00020\b2\u0006\u0010%\u001a\u00020\u000b2\u0006\u0010&\u001a\u00020\u000b2\u0006\u00102\u001a\u00020\u00122\b\b\u0002\u0010?\u001a\u00020\u0012H\u0002¢\u0006\u0004\b@\u0010A\u001aG\u0010E\u001a\u0010\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u0000\u0018\u00010D*\u00020\b2\f\u0010C\u001a\b\u0012\u0004\u0012\u00020\u00000B2\u0006\u0010%\u001a\u00020\u000b2\u0006\u00102\u001a\u00020\u00122\u0006\u0010?\u001a\u00020\u0012H\u0002¢\u0006\u0004\bE\u0010F\u001a-\u0010G\u001a\u00020\u000b*\u00020\b2\u0006\u00105\u001a\u00020\u00022\b\b\u0002\u0010%\u001a\u00020\u000b2\b\b\u0002\u00102\u001a\u00020\u0012¢\u0006\u0004\bG\u0010H\u001a-\u0010J\u001a\u00020\u000b*\u00020\b2\u0006\u0010I\u001a\u00020\u00002\b\b\u0002\u0010%\u001a\u00020\u000b2\b\b\u0002\u00102\u001a\u00020\u0012¢\u0006\u0004\bJ\u0010K\u001a-\u0010L\u001a\u00020\u000b*\u00020\b2\u0006\u00105\u001a\u00020\u00022\b\b\u0002\u0010%\u001a\u00020\u000b2\b\b\u0002\u00102\u001a\u00020\u0012¢\u0006\u0004\bL\u0010H\u001a-\u0010M\u001a\u00020\u000b*\u00020\b2\u0006\u0010I\u001a\u00020\u00002\b\b\u0002\u0010%\u001a\u00020\u000b2\b\b\u0002\u00102\u001a\u00020\u0012¢\u0006\u0004\bM\u0010K\u001a&\u0010N\u001a\u00020\u0012*\u00020\b2\u0006\u00100\u001a\u00020\b2\b\b\u0002\u00102\u001a\u00020\u0012H\u0086\u0002¢\u0006\u0004\bN\u0010:\u001a&\u0010O\u001a\u00020\u0012*\u00020\b2\u0006\u00105\u001a\u00020\u00022\b\b\u0002\u00102\u001a\u00020\u0012H\u0086\u0002¢\u0006\u0004\bO\u00107\u001a?\u0010S\u001a\b\u0012\u0004\u0012\u00020\u00150R*\u00020\b2\u0006\u0010P\u001a\u00020\u00012\b\b\u0002\u0010%\u001a\u00020\u000b2\b\b\u0002\u00102\u001a\u00020\u00122\b\b\u0002\u0010Q\u001a\u00020\u000bH\u0002¢\u0006\u0004\bS\u0010T\u001aG\u0010V\u001a\b\u0012\u0004\u0012\u00020\u00150R*\u00020\b2\u000e\u0010P\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00000U2\b\b\u0002\u0010%\u001a\u00020\u000b2\b\b\u0002\u00102\u001a\u00020\u00122\b\b\u0002\u0010Q\u001a\u00020\u000bH\u0002¢\u0006\u0004\bV\u0010W\u001a\u0017\u0010Y\u001a\u00020X2\u0006\u0010Q\u001a\u00020\u000bH\u0000¢\u0006\u0004\bY\u0010Z\u001a?\u0010\\\u001a\b\u0012\u0004\u0012\u00020\u00000[*\u00020\b2\u0012\u0010P\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00000U\"\u00020\u00002\b\b\u0002\u00102\u001a\u00020\u00122\b\b\u0002\u0010Q\u001a\u00020\u000b¢\u0006\u0004\b\\\u0010]\u001a7\u0010^\u001a\b\u0012\u0004\u0012\u00020\u00000R*\u00020\b2\n\u0010P\u001a\u00020\u0001\"\u00020\u00022\b\b\u0002\u00102\u001a\u00020\u00122\b\b\u0002\u0010Q\u001a\u00020\u000b¢\u0006\u0004\b^\u0010_\u001a7\u0010`\u001a\b\u0012\u0004\u0012\u00020\u00000[*\u00020\b2\n\u0010P\u001a\u00020\u0001\"\u00020\u00022\b\b\u0002\u00102\u001a\u00020\u00122\b\b\u0002\u0010Q\u001a\u00020\u000b¢\u0006\u0004\b`\u0010a\u001a1\u0010b\u001a\b\u0012\u0004\u0012\u00020\u00000[*\u00020\b2\u0006\u0010\u0019\u001a\u00020\u00002\u0006\u00102\u001a\u00020\u00122\u0006\u0010Q\u001a\u00020\u000bH\u0002¢\u0006\u0004\bb\u0010c\u001a\u0017\u0010d\u001a\b\u0012\u0004\u0012\u00020\u00000R*\u00020\b¢\u0006\u0004\bd\u0010e\u001a\u0017\u0010f\u001a\b\u0012\u0004\u0012\u00020\u00000[*\u00020\b¢\u0006\u0004\bf\u0010g\u001a\u001f\u0010h\u001a\u00020\u0012*\u0004\u0018\u00010\b2\b\u00100\u001a\u0004\u0018\u00010\bH\u0000¢\u0006\u0004\bh\u0010i\u001a\u0015\u0010j\u001a\u0004\u0018\u00010\u0012*\u00020\u0000H\u0007¢\u0006\u0004\bj\u0010k\"\u0015\u0010n\u001a\u00020\u000b*\u00020\b8F¢\u0006\u0006\u001a\u0004\bl\u0010m¨\u0006o"}, m29992d2 = {BuildConfig.FLAVOR, BuildConfig.FLAVOR, BuildConfig.FLAVOR, "chars", "o1", "(Ljava/lang/String;[C)Ljava/lang/String;", "q1", "p1", BuildConfig.FLAVOR, "n1", "(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;", BuildConfig.FLAVOR, "length", "padChar", "x0", "(Ljava/lang/CharSequence;IC)Ljava/lang/CharSequence;", "y0", "(Ljava/lang/String;IC)Ljava/lang/String;", BuildConfig.FLAVOR, "p0", "(Ljava/lang/CharSequence;)Z", "Lkotlin/ranges/IntRange;", "range", "V0", "(Ljava/lang/CharSequence;Lkotlin/ranges/IntRange;)Ljava/lang/String;", "delimiter", "missingDelimiterValue", "e1", "(Ljava/lang/String;CLjava/lang/String;)Ljava/lang/String;", "f1", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "W0", "X0", "i1", "j1", "a1", "b1", "startIndex", "endIndex", "replacement", "I0", "(Ljava/lang/CharSequence;IILjava/lang/CharSequence;)Ljava/lang/CharSequence;", "prefix", "G0", "(Ljava/lang/String;Ljava/lang/CharSequence;)Ljava/lang/String;", "suffix", "H0", "thisOffset", "other", "otherOffset", "ignoreCase", "F0", "(Ljava/lang/CharSequence;ILjava/lang/CharSequence;IIZ)Z", "char", "R0", "(Ljava/lang/CharSequence;CZ)Z", "c0", "S0", "(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z", "d0", "o0", "(Ljava/lang/CharSequence;[CIZ)I", "u0", "last", "k0", "(Ljava/lang/CharSequence;Ljava/lang/CharSequence;IIZZ)I", BuildConfig.FLAVOR, "strings", "Lkotlin/Pair;", "g0", "(Ljava/lang/CharSequence;Ljava/util/Collection;IZZ)Lkotlin/Pair;", "i0", "(Ljava/lang/CharSequence;CIZ)I", InquiryField.StringField.TYPE, "j0", "(Ljava/lang/CharSequence;Ljava/lang/String;IZ)I", "q0", "r0", "Y", "X", "delimiters", "limit", "Lkotlin/sequences/Sequence;", "z0", "(Ljava/lang/CharSequence;[CIZI)Lkotlin/sequences/Sequence;", BuildConfig.FLAVOR, "A0", "(Ljava/lang/CharSequence;[Ljava/lang/String;IZI)Lkotlin/sequences/Sequence;", BuildConfig.FLAVOR, "J0", "(I)V", BuildConfig.FLAVOR, "L0", "(Ljava/lang/CharSequence;[Ljava/lang/String;ZI)Ljava/util/List;", "O0", "(Ljava/lang/CharSequence;[CZI)Lkotlin/sequences/Sequence;", "K0", "(Ljava/lang/CharSequence;[CZI)Ljava/util/List;", "M0", "(Ljava/lang/CharSequence;Ljava/lang/String;ZI)Ljava/util/List;", "v0", "(Ljava/lang/CharSequence;)Lkotlin/sequences/Sequence;", "w0", "(Ljava/lang/CharSequence;)Ljava/util/List;", "b0", "(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Z", "m1", "(Ljava/lang/String;)Ljava/lang/Boolean;", "h0", "(Ljava/lang/CharSequence;)I", "lastIndex", "kotlin-stdlib"}, m29993k = 5, m29994mv = {2, 2, 0}, m29996xi = 49, m29997xs = "kotlin/text/StringsKt")
public class StringsKt__StringsKt extends C7318x {

    /* JADX INFO: renamed from: kotlin.text.StringsKt__StringsKt$a */
    @Metadata(m29991d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010(\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u0016\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0096\u0002¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m29992d2 = {"kotlin/text/StringsKt__StringsKt$a", "Lkotlin/sequences/Sequence;", BuildConfig.FLAVOR, "iterator", "()Ljava/util/Iterator;", "kotlin-stdlib"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
    public static final class C7291a implements Sequence<String> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ CharSequence f28208a;

        public C7291a(CharSequence charSequence) {
            this.f28208a = charSequence;
        }

        @Override // p638kotlin.sequences.Sequence
        public Iterator<String> iterator() {
            return new C7302h(this.f28208a);
        }
    }

    /* JADX INFO: renamed from: A0 */
    public static final Sequence<IntRange> m30450A0(CharSequence charSequence, String[] strArr, int i10, final boolean z10, int i11) {
        m30459J0(i11);
        final List listM30133e = C7212l.m30133e(strArr);
        return new C7296c(charSequence, i10, i11, new Function2() { // from class: kotlin.text.z
            @Override // p638kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return StringsKt__StringsKt.m30454E0(listM30133e, z10, (CharSequence) obj, ((Integer) obj2).intValue());
            }
        });
    }

    /* JADX INFO: renamed from: B0 */
    public static /* synthetic */ Sequence m30451B0(CharSequence charSequence, char[] cArr, int i10, boolean z10, int i11, int i12, Object obj) {
        if ((i12 & 2) != 0) {
            i10 = 0;
        }
        if ((i12 & 4) != 0) {
            z10 = false;
        }
        if ((i12 & 8) != 0) {
            i11 = 0;
        }
        return m30524z0(charSequence, cArr, i10, z10, i11);
    }

    /* JADX INFO: renamed from: C0 */
    public static /* synthetic */ Sequence m30452C0(CharSequence charSequence, String[] strArr, int i10, boolean z10, int i11, int i12, Object obj) {
        if ((i12 & 2) != 0) {
            i10 = 0;
        }
        if ((i12 & 4) != 0) {
            z10 = false;
        }
        if ((i12 & 8) != 0) {
            i11 = 0;
        }
        return m30450A0(charSequence, strArr, i10, z10, i11);
    }

    /* JADX INFO: renamed from: D0 */
    public static final Pair m30453D0(char[] cArr, boolean z10, CharSequence DelimitedRangesSequence, int i10) {
        Intrinsics.checkNotNullParameter(DelimitedRangesSequence, "$this$DelimitedRangesSequence");
        int iM30510o0 = m30510o0(DelimitedRangesSequence, cArr, i10, z10);
        if (iM30510o0 < 0) {
            return null;
        }
        return C13951s.m52708a(Integer.valueOf(iM30510o0), 1);
    }

    /* JADX INFO: renamed from: E0 */
    public static final Pair m30454E0(List list, boolean z10, CharSequence DelimitedRangesSequence, int i10) {
        Intrinsics.checkNotNullParameter(DelimitedRangesSequence, "$this$DelimitedRangesSequence");
        Pair<Integer, String> pairM30494g0 = m30494g0(DelimitedRangesSequence, list, i10, z10, false);
        if (pairM30494g0 != null) {
            return C13951s.m52708a(pairM30494g0.m30000c(), Integer.valueOf(pairM30494g0.m30001d().length()));
        }
        return null;
    }

    /* JADX INFO: renamed from: F0 */
    public static final boolean m30455F0(@NotNull CharSequence charSequence, int i10, @NotNull CharSequence other, int i11, int i12, boolean z10) {
        Intrinsics.checkNotNullParameter(charSequence, "<this>");
        Intrinsics.checkNotNullParameter(other, "other");
        if (i11 < 0 || i10 < 0 || i10 > charSequence.length() - i12 || i11 > other.length() - i12) {
            return false;
        }
        for (int i13 = 0; i13 < i12; i13++) {
            if (!C7294b.m30528d(charSequence.charAt(i10 + i13), other.charAt(i11 + i13), z10)) {
                return false;
            }
        }
        return true;
    }

    @NotNull
    /* JADX INFO: renamed from: G0 */
    public static String m30456G0(@NotNull String str, @NotNull CharSequence prefix) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        Intrinsics.checkNotNullParameter(prefix, "prefix");
        if (!m30471U0(str, prefix, false, 2, null)) {
            return str;
        }
        String strSubstring = str.substring(prefix.length());
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        return strSubstring;
    }

    @NotNull
    /* JADX INFO: renamed from: H0 */
    public static String m30457H0(@NotNull String str, @NotNull CharSequence suffix) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        Intrinsics.checkNotNullParameter(suffix, "suffix");
        if (!m30492f0(str, suffix, false, 2, null)) {
            return str;
        }
        String strSubstring = str.substring(0, str.length() - suffix.length());
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        return strSubstring;
    }

    @NotNull
    /* JADX INFO: renamed from: I0 */
    public static final CharSequence m30458I0(@NotNull CharSequence charSequence, int i10, int i11, @NotNull CharSequence replacement) {
        Intrinsics.checkNotNullParameter(charSequence, "<this>");
        Intrinsics.checkNotNullParameter(replacement, "replacement");
        if (i11 >= i10) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append(charSequence, 0, i10);
            Intrinsics.checkNotNullExpressionValue(sb2, "append(...)");
            sb2.append(replacement);
            sb2.append(charSequence, i11, charSequence.length());
            Intrinsics.checkNotNullExpressionValue(sb2, "append(...)");
            return sb2;
        }
        throw new IndexOutOfBoundsException("End index (" + i11 + ") is less than start index (" + i10 + ").");
    }

    /* JADX INFO: renamed from: J0 */
    public static final void m30459J0(int i10) {
        if (i10 >= 0) {
            return;
        }
        throw new IllegalArgumentException(("Limit must be non-negative, but was " + i10).toString());
    }

    @NotNull
    /* JADX INFO: renamed from: K0 */
    public static final List<String> m30460K0(@NotNull CharSequence charSequence, @NotNull char[] delimiters, boolean z10, int i10) {
        Intrinsics.checkNotNullParameter(charSequence, "<this>");
        Intrinsics.checkNotNullParameter(delimiters, "delimiters");
        if (delimiters.length == 1) {
            return m30462M0(charSequence, String.valueOf(delimiters[0]), z10, i10);
        }
        Iterable iterableM51120n = C13422p.m51120n(m30451B0(charSequence, delimiters, 0, z10, i10, 2, null));
        ArrayList arrayList = new ArrayList(C7222q.m30228u(iterableM51120n, 10));
        Iterator it = iterableM51120n.iterator();
        while (it.hasNext()) {
            arrayList.add(m30473V0(charSequence, (IntRange) it.next()));
        }
        return arrayList;
    }

    @NotNull
    /* JADX INFO: renamed from: L0 */
    public static final List<String> m30461L0(@NotNull CharSequence charSequence, @NotNull String[] delimiters, boolean z10, int i10) {
        Intrinsics.checkNotNullParameter(charSequence, "<this>");
        Intrinsics.checkNotNullParameter(delimiters, "delimiters");
        if (delimiters.length == 1) {
            String str = delimiters[0];
            if (str.length() != 0) {
                return m30462M0(charSequence, str, z10, i10);
            }
        }
        Iterable iterableM51120n = C13422p.m51120n(m30452C0(charSequence, delimiters, 0, z10, i10, 2, null));
        ArrayList arrayList = new ArrayList(C7222q.m30228u(iterableM51120n, 10));
        Iterator it = iterableM51120n.iterator();
        while (it.hasNext()) {
            arrayList.add(m30473V0(charSequence, (IntRange) it.next()));
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: M0 */
    public static final List<String> m30462M0(CharSequence charSequence, String str, boolean z10, int i10) {
        m30459J0(i10);
        int length = 0;
        int iM30500j0 = m30500j0(charSequence, str, 0, z10);
        if (iM30500j0 == -1 || i10 == 1) {
            return C7218o.m30201d(charSequence.toString());
        }
        boolean z11 = i10 > 0;
        ArrayList arrayList = new ArrayList(z11 ? C7285d.m30411f(i10, 10) : 10);
        do {
            arrayList.add(charSequence.subSequence(length, iM30500j0).toString());
            length = str.length() + iM30500j0;
            if (z11 && arrayList.size() == i10 - 1) {
                break;
            }
            iM30500j0 = m30500j0(charSequence, str, length, z10);
        } while (iM30500j0 != -1);
        arrayList.add(charSequence.subSequence(length, charSequence.length()).toString());
        return arrayList;
    }

    /* JADX INFO: renamed from: N0 */
    public static /* synthetic */ List m30463N0(CharSequence charSequence, char[] cArr, boolean z10, int i10, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            z10 = false;
        }
        if ((i11 & 4) != 0) {
            i10 = 0;
        }
        return m30460K0(charSequence, cArr, z10, i10);
    }

    @NotNull
    /* JADX INFO: renamed from: O0 */
    public static final Sequence<String> m30464O0(@NotNull final CharSequence charSequence, @NotNull char[] delimiters, boolean z10, int i10) {
        Intrinsics.checkNotNullParameter(charSequence, "<this>");
        Intrinsics.checkNotNullParameter(delimiters, "delimiters");
        return C13422p.m51130x(m30451B0(charSequence, delimiters, 0, z10, i10, 2, null), new Function1() { // from class: kotlin.text.a0
            @Override // p638kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return StringsKt__StringsKt.m30466Q0(charSequence, (IntRange) obj);
            }
        });
    }

    /* JADX INFO: renamed from: P0 */
    public static /* synthetic */ Sequence m30465P0(CharSequence charSequence, char[] cArr, boolean z10, int i10, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            z10 = false;
        }
        if ((i11 & 4) != 0) {
            i10 = 0;
        }
        return m30464O0(charSequence, cArr, z10, i10);
    }

    /* JADX INFO: renamed from: Q0 */
    public static final String m30466Q0(CharSequence charSequence, IntRange it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return m30473V0(charSequence, it);
    }

    /* JADX INFO: renamed from: R0 */
    public static final boolean m30467R0(@NotNull CharSequence charSequence, char c10, boolean z10) {
        Intrinsics.checkNotNullParameter(charSequence, "<this>");
        return charSequence.length() > 0 && C7294b.m30528d(charSequence.charAt(0), c10, z10);
    }

    /* JADX INFO: renamed from: S0 */
    public static final boolean m30468S0(@NotNull CharSequence charSequence, @NotNull CharSequence prefix, boolean z10) {
        Intrinsics.checkNotNullParameter(charSequence, "<this>");
        Intrinsics.checkNotNullParameter(prefix, "prefix");
        return (!z10 && (charSequence instanceof String) && (prefix instanceof String)) ? C7318x.m30637T((String) charSequence, (String) prefix, false, 2, null) : m30455F0(charSequence, 0, prefix, 0, prefix.length(), z10);
    }

    /* JADX INFO: renamed from: T0 */
    public static /* synthetic */ boolean m30469T0(CharSequence charSequence, char c10, boolean z10, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z10 = false;
        }
        return m30467R0(charSequence, c10, z10);
    }

    /* JADX INFO: renamed from: U0 */
    public static /* synthetic */ boolean m30471U0(CharSequence charSequence, CharSequence charSequence2, boolean z10, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z10 = false;
        }
        return m30468S0(charSequence, charSequence2, z10);
    }

    @NotNull
    /* JADX INFO: renamed from: V0 */
    public static final String m30473V0(@NotNull CharSequence charSequence, @NotNull IntRange range) {
        Intrinsics.checkNotNullParameter(charSequence, "<this>");
        Intrinsics.checkNotNullParameter(range, "range");
        return charSequence.subSequence(range.mo30392b().intValue(), range.mo30393c().intValue() + 1).toString();
    }

    @NotNull
    /* JADX INFO: renamed from: W0 */
    public static final String m30475W0(@NotNull String str, char c10, @NotNull String missingDelimiterValue) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        Intrinsics.checkNotNullParameter(missingDelimiterValue, "missingDelimiterValue");
        int iM30506m0 = m30506m0(str, c10, 0, false, 6, null);
        if (iM30506m0 == -1) {
            return missingDelimiterValue;
        }
        String strSubstring = str.substring(iM30506m0 + 1, str.length());
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        return strSubstring;
    }

    /* JADX INFO: renamed from: X */
    public static final boolean m30476X(@NotNull CharSequence charSequence, char c10, boolean z10) {
        Intrinsics.checkNotNullParameter(charSequence, "<this>");
        return m30506m0(charSequence, c10, 0, z10, 2, null) >= 0;
    }

    @NotNull
    /* JADX INFO: renamed from: X0 */
    public static String m30477X0(@NotNull String str, @NotNull String delimiter, @NotNull String missingDelimiterValue) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        Intrinsics.checkNotNullParameter(delimiter, "delimiter");
        Intrinsics.checkNotNullParameter(missingDelimiterValue, "missingDelimiterValue");
        int iM30508n0 = m30508n0(str, delimiter, 0, false, 6, null);
        if (iM30508n0 == -1) {
            return missingDelimiterValue;
        }
        String strSubstring = str.substring(iM30508n0 + delimiter.length(), str.length());
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        return strSubstring;
    }

    /* JADX INFO: renamed from: Y */
    public static boolean m30478Y(@NotNull CharSequence charSequence, @NotNull CharSequence other, boolean z10) {
        Intrinsics.checkNotNullParameter(charSequence, "<this>");
        Intrinsics.checkNotNullParameter(other, "other");
        if (other instanceof String) {
            return m30508n0(charSequence, (String) other, 0, z10, 2, null) >= 0;
        }
        return m30504l0(charSequence, other, 0, charSequence.length(), z10, false, 16, null) >= 0;
    }

    /* JADX INFO: renamed from: Y0 */
    public static /* synthetic */ String m30479Y0(String str, char c10, String str2, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            str2 = str;
        }
        return m30475W0(str, c10, str2);
    }

    /* JADX INFO: renamed from: Z */
    public static /* synthetic */ boolean m30480Z(CharSequence charSequence, char c10, boolean z10, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z10 = false;
        }
        return m30476X(charSequence, c10, z10);
    }

    /* JADX INFO: renamed from: Z0 */
    public static /* synthetic */ String m30481Z0(String str, String str2, String str3, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            str3 = str;
        }
        return m30477X0(str, str2, str3);
    }

    /* JADX INFO: renamed from: a0 */
    public static /* synthetic */ boolean m30482a0(CharSequence charSequence, CharSequence charSequence2, boolean z10, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z10 = false;
        }
        return m30478Y(charSequence, charSequence2, z10);
    }

    @NotNull
    /* JADX INFO: renamed from: a1 */
    public static String m30483a1(@NotNull String str, char c10, @NotNull String missingDelimiterValue) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        Intrinsics.checkNotNullParameter(missingDelimiterValue, "missingDelimiterValue");
        int iM30517s0 = m30517s0(str, c10, 0, false, 6, null);
        if (iM30517s0 == -1) {
            return missingDelimiterValue;
        }
        String strSubstring = str.substring(iM30517s0 + 1, str.length());
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        return strSubstring;
    }

    /* JADX INFO: renamed from: b0 */
    public static final boolean m30484b0(@Nullable CharSequence charSequence, @Nullable CharSequence charSequence2) {
        if ((charSequence instanceof String) && (charSequence2 instanceof String)) {
            return Intrinsics.m30301c(charSequence, charSequence2);
        }
        if (charSequence == charSequence2) {
            return true;
        }
        if (charSequence == null || charSequence2 == null || charSequence.length() != charSequence2.length()) {
            return false;
        }
        int length = charSequence.length();
        for (int i10 = 0; i10 < length; i10++) {
            if (charSequence.charAt(i10) != charSequence2.charAt(i10)) {
                return false;
            }
        }
        return true;
    }

    @NotNull
    /* JADX INFO: renamed from: b1 */
    public static final String m30485b1(@NotNull String str, @NotNull String delimiter, @NotNull String missingDelimiterValue) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        Intrinsics.checkNotNullParameter(delimiter, "delimiter");
        Intrinsics.checkNotNullParameter(missingDelimiterValue, "missingDelimiterValue");
        int iM30518t0 = m30518t0(str, delimiter, 0, false, 6, null);
        if (iM30518t0 == -1) {
            return missingDelimiterValue;
        }
        String strSubstring = str.substring(iM30518t0 + delimiter.length(), str.length());
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        return strSubstring;
    }

    /* JADX INFO: renamed from: c0 */
    public static final boolean m30486c0(@NotNull CharSequence charSequence, char c10, boolean z10) {
        Intrinsics.checkNotNullParameter(charSequence, "<this>");
        return charSequence.length() > 0 && C7294b.m30528d(charSequence.charAt(m30496h0(charSequence)), c10, z10);
    }

    /* JADX INFO: renamed from: c1 */
    public static /* synthetic */ String m30487c1(String str, char c10, String str2, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            str2 = str;
        }
        return m30483a1(str, c10, str2);
    }

    /* JADX INFO: renamed from: d0 */
    public static final boolean m30488d0(@NotNull CharSequence charSequence, @NotNull CharSequence suffix, boolean z10) {
        Intrinsics.checkNotNullParameter(charSequence, "<this>");
        Intrinsics.checkNotNullParameter(suffix, "suffix");
        return (!z10 && (charSequence instanceof String) && (suffix instanceof String)) ? C7318x.m30621D((String) charSequence, (String) suffix, false, 2, null) : m30455F0(charSequence, charSequence.length() - suffix.length(), suffix, 0, suffix.length(), z10);
    }

    /* JADX INFO: renamed from: d1 */
    public static /* synthetic */ String m30489d1(String str, String str2, String str3, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            str3 = str;
        }
        return m30485b1(str, str2, str3);
    }

    /* JADX INFO: renamed from: e0 */
    public static /* synthetic */ boolean m30490e0(CharSequence charSequence, char c10, boolean z10, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z10 = false;
        }
        return m30486c0(charSequence, c10, z10);
    }

    @NotNull
    /* JADX INFO: renamed from: e1 */
    public static final String m30491e1(@NotNull String str, char c10, @NotNull String missingDelimiterValue) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        Intrinsics.checkNotNullParameter(missingDelimiterValue, "missingDelimiterValue");
        int iM30506m0 = m30506m0(str, c10, 0, false, 6, null);
        if (iM30506m0 == -1) {
            return missingDelimiterValue;
        }
        String strSubstring = str.substring(0, iM30506m0);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        return strSubstring;
    }

    /* JADX INFO: renamed from: f0 */
    public static /* synthetic */ boolean m30492f0(CharSequence charSequence, CharSequence charSequence2, boolean z10, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z10 = false;
        }
        return m30488d0(charSequence, charSequence2, z10);
    }

    @NotNull
    /* JADX INFO: renamed from: f1 */
    public static final String m30493f1(@NotNull String str, @NotNull String delimiter, @NotNull String missingDelimiterValue) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        Intrinsics.checkNotNullParameter(delimiter, "delimiter");
        Intrinsics.checkNotNullParameter(missingDelimiterValue, "missingDelimiterValue");
        int iM30508n0 = m30508n0(str, delimiter, 0, false, 6, null);
        if (iM30508n0 == -1) {
            return missingDelimiterValue;
        }
        String strSubstring = str.substring(0, iM30508n0);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        return strSubstring;
    }

    /* JADX INFO: renamed from: g0 */
    public static final Pair<Integer, String> m30494g0(CharSequence charSequence, Collection<String> collection, int i10, boolean z10, boolean z11) {
        CharSequence charSequence2;
        Object next;
        boolean z12;
        Object next2;
        if (!z10 && collection.size() == 1) {
            String str = (String) CollectionsKt.m30055z0(collection);
            int iM30508n0 = !z11 ? m30508n0(charSequence, str, i10, false, 4, null) : m30518t0(charSequence, str, i10, false, 4, null);
            if (iM30508n0 < 0) {
                return null;
            }
            return C13951s.m52708a(Integer.valueOf(iM30508n0), str);
        }
        CharSequence charSequence3 = charSequence;
        C7282a intRange = !z11 ? new IntRange(C7285d.m30408c(i10, 0), charSequence3.length()) : C7285d.m30419n(C7285d.m30411f(i10, m30496h0(charSequence3)), 0);
        if (charSequence3 instanceof String) {
            int iM30397d = intRange.getFirst();
            int iM30398e = intRange.getLast();
            int iM30399f = intRange.getStep();
            if ((iM30399f > 0 && iM30397d <= iM30398e) || (iM30399f < 0 && iM30398e <= iM30397d)) {
                int i11 = iM30397d;
                while (true) {
                    Iterator<T> it = collection.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            z12 = z10;
                            next2 = null;
                            break;
                        }
                        next2 = it.next();
                        String str2 = (String) next2;
                        z12 = z10;
                        if (C7318x.m30625H(str2, 0, (String) charSequence3, i11, str2.length(), z12)) {
                            break;
                        }
                        z10 = z12;
                    }
                    String str3 = (String) next2;
                    if (str3 != null) {
                        return C13951s.m52708a(Integer.valueOf(i11), str3);
                    }
                    if (i11 != iM30398e) {
                        i11 += iM30399f;
                        z10 = z12;
                    }
                }
            }
        } else {
            boolean z13 = z10;
            int iM30397d2 = intRange.getFirst();
            int iM30398e2 = intRange.getLast();
            int iM30399f2 = intRange.getStep();
            if ((iM30399f2 > 0 && iM30397d2 <= iM30398e2) || (iM30399f2 < 0 && iM30398e2 <= iM30397d2)) {
                int i12 = iM30397d2;
                while (true) {
                    Iterator<T> it2 = collection.iterator();
                    while (true) {
                        if (!it2.hasNext()) {
                            charSequence2 = charSequence3;
                            next = null;
                            break;
                        }
                        next = it2.next();
                        String str4 = (String) next;
                        boolean z14 = z13;
                        charSequence2 = charSequence3;
                        z13 = z14;
                        if (m30455F0(str4, 0, charSequence2, i12, str4.length(), z14)) {
                            break;
                        }
                        charSequence3 = charSequence2;
                    }
                    String str5 = (String) next;
                    if (str5 != null) {
                        return C13951s.m52708a(Integer.valueOf(i12), str5);
                    }
                    if (i12 != iM30398e2) {
                        i12 += iM30399f2;
                        charSequence3 = charSequence2;
                    }
                }
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: g1 */
    public static /* synthetic */ String m30495g1(String str, char c10, String str2, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            str2 = str;
        }
        return m30491e1(str, c10, str2);
    }

    /* JADX INFO: renamed from: h0 */
    public static final int m30496h0(@NotNull CharSequence charSequence) {
        Intrinsics.checkNotNullParameter(charSequence, "<this>");
        return charSequence.length() - 1;
    }

    /* JADX INFO: renamed from: h1 */
    public static /* synthetic */ String m30497h1(String str, String str2, String str3, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            str3 = str;
        }
        return m30493f1(str, str2, str3);
    }

    /* JADX INFO: renamed from: i0 */
    public static final int m30498i0(@NotNull CharSequence charSequence, char c10, int i10, boolean z10) {
        Intrinsics.checkNotNullParameter(charSequence, "<this>");
        return (z10 || !(charSequence instanceof String)) ? m30510o0(charSequence, new char[]{c10}, i10, z10) : ((String) charSequence).indexOf(c10, i10);
    }

    @NotNull
    /* JADX INFO: renamed from: i1 */
    public static final String m30499i1(@NotNull String str, char c10, @NotNull String missingDelimiterValue) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        Intrinsics.checkNotNullParameter(missingDelimiterValue, "missingDelimiterValue");
        int iM30517s0 = m30517s0(str, c10, 0, false, 6, null);
        if (iM30517s0 == -1) {
            return missingDelimiterValue;
        }
        String strSubstring = str.substring(0, iM30517s0);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        return strSubstring;
    }

    /* JADX INFO: renamed from: j0 */
    public static final int m30500j0(@NotNull CharSequence charSequence, @NotNull String string, int i10, boolean z10) {
        Intrinsics.checkNotNullParameter(charSequence, "<this>");
        Intrinsics.checkNotNullParameter(string, "string");
        return (z10 || !(charSequence instanceof String)) ? m30504l0(charSequence, string, i10, charSequence.length(), z10, false, 16, null) : ((String) charSequence).indexOf(string, i10);
    }

    @NotNull
    /* JADX INFO: renamed from: j1 */
    public static final String m30501j1(@NotNull String str, @NotNull String delimiter, @NotNull String missingDelimiterValue) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        Intrinsics.checkNotNullParameter(delimiter, "delimiter");
        Intrinsics.checkNotNullParameter(missingDelimiterValue, "missingDelimiterValue");
        int iM30518t0 = m30518t0(str, delimiter, 0, false, 6, null);
        if (iM30518t0 == -1) {
            return missingDelimiterValue;
        }
        String strSubstring = str.substring(0, iM30518t0);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        return strSubstring;
    }

    /* JADX INFO: renamed from: k0 */
    public static final int m30502k0(CharSequence charSequence, CharSequence charSequence2, int i10, int i11, boolean z10, boolean z11) {
        C7282a intRange = !z11 ? new IntRange(C7285d.m30408c(i10, 0), C7285d.m30411f(i11, charSequence.length())) : C7285d.m30419n(C7285d.m30411f(i10, m30496h0(charSequence)), C7285d.m30408c(i11, 0));
        if ((charSequence instanceof String) && (charSequence2 instanceof String)) {
            int iM30397d = intRange.getFirst();
            int iM30398e = intRange.getLast();
            int iM30399f = intRange.getStep();
            if ((iM30399f <= 0 || iM30397d > iM30398e) && (iM30399f >= 0 || iM30398e > iM30397d)) {
                return -1;
            }
            int i12 = iM30397d;
            while (true) {
                String str = (String) charSequence2;
                boolean z12 = z10;
                if (C7318x.m30625H(str, 0, (String) charSequence, i12, str.length(), z12)) {
                    return i12;
                }
                if (i12 == iM30398e) {
                    return -1;
                }
                i12 += iM30399f;
                z10 = z12;
            }
        } else {
            boolean z13 = z10;
            int iM30397d2 = intRange.getFirst();
            int iM30398e2 = intRange.getLast();
            int iM30399f2 = intRange.getStep();
            if ((iM30399f2 <= 0 || iM30397d2 > iM30398e2) && (iM30399f2 >= 0 || iM30398e2 > iM30397d2)) {
                return -1;
            }
            int i13 = iM30397d2;
            while (true) {
                boolean z14 = z13;
                CharSequence charSequence3 = charSequence;
                CharSequence charSequence4 = charSequence2;
                z13 = z14;
                if (m30455F0(charSequence4, 0, charSequence3, i13, charSequence2.length(), z14)) {
                    return i13;
                }
                if (i13 == iM30398e2) {
                    return -1;
                }
                i13 += iM30399f2;
                charSequence2 = charSequence4;
                charSequence = charSequence3;
            }
        }
    }

    /* JADX INFO: renamed from: k1 */
    public static /* synthetic */ String m30503k1(String str, char c10, String str2, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            str2 = str;
        }
        return m30499i1(str, c10, str2);
    }

    /* JADX INFO: renamed from: l0 */
    public static /* synthetic */ int m30504l0(CharSequence charSequence, CharSequence charSequence2, int i10, int i11, boolean z10, boolean z11, int i12, Object obj) {
        if ((i12 & 16) != 0) {
            z11 = false;
        }
        return m30502k0(charSequence, charSequence2, i10, i11, z10, z11);
    }

    /* JADX INFO: renamed from: l1 */
    public static /* synthetic */ String m30505l1(String str, String str2, String str3, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            str3 = str;
        }
        return m30501j1(str, str2, str3);
    }

    /* JADX INFO: renamed from: m0 */
    public static /* synthetic */ int m30506m0(CharSequence charSequence, char c10, int i10, boolean z10, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            i10 = 0;
        }
        if ((i11 & 4) != 0) {
            z10 = false;
        }
        return m30498i0(charSequence, c10, i10, z10);
    }

    @Nullable
    /* JADX INFO: renamed from: m1 */
    public static Boolean m30507m1(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        if (Intrinsics.m30301c(str, "true")) {
            return Boolean.TRUE;
        }
        if (Intrinsics.m30301c(str, "false")) {
            return Boolean.FALSE;
        }
        return null;
    }

    /* JADX INFO: renamed from: n0 */
    public static /* synthetic */ int m30508n0(CharSequence charSequence, String str, int i10, boolean z10, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            i10 = 0;
        }
        if ((i11 & 4) != 0) {
            z10 = false;
        }
        return m30500j0(charSequence, str, i10, z10);
    }

    @NotNull
    /* JADX INFO: renamed from: n1 */
    public static CharSequence m30509n1(@NotNull CharSequence charSequence) {
        Intrinsics.checkNotNullParameter(charSequence, "<this>");
        int length = charSequence.length() - 1;
        int i10 = 0;
        boolean z10 = false;
        while (i10 <= length) {
            boolean zM30428c = CharsKt__CharJVMKt.m30428c(charSequence.charAt(!z10 ? i10 : length));
            if (z10) {
                if (!zM30428c) {
                    break;
                }
                length--;
            } else if (zM30428c) {
                i10++;
            } else {
                z10 = true;
            }
        }
        return charSequence.subSequence(i10, length + 1);
    }

    /* JADX INFO: renamed from: o0 */
    public static final int m30510o0(@NotNull CharSequence charSequence, @NotNull char[] chars, int i10, boolean z10) {
        Intrinsics.checkNotNullParameter(charSequence, "<this>");
        Intrinsics.checkNotNullParameter(chars, "chars");
        if (!z10 && chars.length == 1 && (charSequence instanceof String)) {
            return ((String) charSequence).indexOf(C7214m.m30182b0(chars), i10);
        }
        int iM30408c = C7285d.m30408c(i10, 0);
        int iM30496h0 = m30496h0(charSequence);
        if (iM30408c > iM30496h0) {
            return -1;
        }
        while (true) {
            char cCharAt = charSequence.charAt(iM30408c);
            for (char c10 : chars) {
                if (C7294b.m30528d(c10, cCharAt, z10)) {
                    return iM30408c;
                }
            }
            if (iM30408c == iM30496h0) {
                return -1;
            }
            iM30408c++;
        }
    }

    @NotNull
    /* JADX INFO: renamed from: o1 */
    public static String m30511o1(@NotNull String str, @NotNull char... chars) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        Intrinsics.checkNotNullParameter(chars, "chars");
        int length = str.length() - 1;
        int i10 = 0;
        boolean z10 = false;
        while (i10 <= length) {
            boolean zM30158D = C7214m.m30158D(chars, str.charAt(!z10 ? i10 : length));
            if (z10) {
                if (!zM30158D) {
                    break;
                }
                length--;
            } else if (zM30158D) {
                i10++;
            } else {
                z10 = true;
            }
        }
        return str.subSequence(i10, length + 1).toString();
    }

    /* JADX INFO: renamed from: p0 */
    public static boolean m30512p0(@NotNull CharSequence charSequence) {
        Intrinsics.checkNotNullParameter(charSequence, "<this>");
        for (int i10 = 0; i10 < charSequence.length(); i10++) {
            if (!CharsKt__CharJVMKt.m30428c(charSequence.charAt(i10))) {
                return false;
            }
        }
        return true;
    }

    @NotNull
    /* JADX INFO: renamed from: p1 */
    public static String m30513p1(@NotNull String str, @NotNull char... chars) {
        CharSequence charSequenceSubSequence;
        Intrinsics.checkNotNullParameter(str, "<this>");
        Intrinsics.checkNotNullParameter(chars, "chars");
        int length = str.length() - 1;
        if (length < 0) {
            charSequenceSubSequence = BuildConfig.FLAVOR;
            break;
        }
        while (true) {
            int i10 = length - 1;
            if (!C7214m.m30158D(chars, str.charAt(length))) {
                charSequenceSubSequence = str.subSequence(0, length + 1);
                break;
            }
            if (i10 < 0) {
                charSequenceSubSequence = BuildConfig.FLAVOR;
                break;
            }
            length = i10;
        }
        return charSequenceSubSequence.toString();
    }

    /* JADX INFO: renamed from: q0 */
    public static final int m30514q0(@NotNull CharSequence charSequence, char c10, int i10, boolean z10) {
        Intrinsics.checkNotNullParameter(charSequence, "<this>");
        return (z10 || !(charSequence instanceof String)) ? m30519u0(charSequence, new char[]{c10}, i10, z10) : ((String) charSequence).lastIndexOf(c10, i10);
    }

    @NotNull
    /* JADX INFO: renamed from: q1 */
    public static String m30515q1(@NotNull String str, @NotNull char... chars) {
        CharSequence charSequenceSubSequence;
        Intrinsics.checkNotNullParameter(str, "<this>");
        Intrinsics.checkNotNullParameter(chars, "chars");
        int length = str.length();
        for (int i10 = 0; i10 < length; i10++) {
            if (!C7214m.m30158D(chars, str.charAt(i10))) {
                charSequenceSubSequence = str.subSequence(i10, str.length());
                return charSequenceSubSequence.toString();
            }
        }
        charSequenceSubSequence = BuildConfig.FLAVOR;
        return charSequenceSubSequence.toString();
    }

    /* JADX INFO: renamed from: r0 */
    public static final int m30516r0(@NotNull CharSequence charSequence, @NotNull String string, int i10, boolean z10) {
        Intrinsics.checkNotNullParameter(charSequence, "<this>");
        Intrinsics.checkNotNullParameter(string, "string");
        return (z10 || !(charSequence instanceof String)) ? m30502k0(charSequence, string, i10, 0, z10, true) : ((String) charSequence).lastIndexOf(string, i10);
    }

    /* JADX INFO: renamed from: s0 */
    public static /* synthetic */ int m30517s0(CharSequence charSequence, char c10, int i10, boolean z10, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            i10 = m30496h0(charSequence);
        }
        if ((i11 & 4) != 0) {
            z10 = false;
        }
        return m30514q0(charSequence, c10, i10, z10);
    }

    public static /* synthetic */ List split$default(CharSequence charSequence, String[] strArr, boolean z10, int i10, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            z10 = false;
        }
        if ((i11 & 4) != 0) {
            i10 = 0;
        }
        return m30461L0(charSequence, strArr, z10, i10);
    }

    /* JADX INFO: renamed from: t0 */
    public static /* synthetic */ int m30518t0(CharSequence charSequence, String str, int i10, boolean z10, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            i10 = m30496h0(charSequence);
        }
        if ((i11 & 4) != 0) {
            z10 = false;
        }
        return m30516r0(charSequence, str, i10, z10);
    }

    /* JADX INFO: renamed from: u0 */
    public static final int m30519u0(@NotNull CharSequence charSequence, @NotNull char[] chars, int i10, boolean z10) {
        Intrinsics.checkNotNullParameter(charSequence, "<this>");
        Intrinsics.checkNotNullParameter(chars, "chars");
        if (!z10 && chars.length == 1 && (charSequence instanceof String)) {
            return ((String) charSequence).lastIndexOf(C7214m.m30182b0(chars), i10);
        }
        for (int iM30411f = C7285d.m30411f(i10, m30496h0(charSequence)); -1 < iM30411f; iM30411f--) {
            char cCharAt = charSequence.charAt(iM30411f);
            for (char c10 : chars) {
                if (C7294b.m30528d(c10, cCharAt, z10)) {
                    return iM30411f;
                }
            }
        }
        return -1;
    }

    @NotNull
    /* JADX INFO: renamed from: v0 */
    public static final Sequence<String> m30520v0(@NotNull CharSequence charSequence) {
        Intrinsics.checkNotNullParameter(charSequence, "<this>");
        return new C7291a(charSequence);
    }

    @NotNull
    /* JADX INFO: renamed from: w0 */
    public static List<String> m30521w0(@NotNull CharSequence charSequence) {
        Intrinsics.checkNotNullParameter(charSequence, "<this>");
        return C13422p.m51132z(m30520v0(charSequence));
    }

    @NotNull
    /* JADX INFO: renamed from: x0 */
    public static final CharSequence m30522x0(@NotNull CharSequence charSequence, int i10, char c10) {
        Intrinsics.checkNotNullParameter(charSequence, "<this>");
        if (i10 < 0) {
            throw new IllegalArgumentException("Desired length " + i10 + " is less than zero.");
        }
        if (i10 <= charSequence.length()) {
            return charSequence.subSequence(0, charSequence.length());
        }
        StringBuilder sb2 = new StringBuilder(i10);
        int length = i10 - charSequence.length();
        int i11 = 1;
        if (1 <= length) {
            while (true) {
                sb2.append(c10);
                if (i11 == length) {
                    break;
                }
                i11++;
            }
        }
        sb2.append(charSequence);
        return sb2;
    }

    @NotNull
    /* JADX INFO: renamed from: y0 */
    public static String m30523y0(@NotNull String str, int i10, char c10) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        return m30522x0(str, i10, c10).toString();
    }

    /* JADX INFO: renamed from: z0 */
    public static final Sequence<IntRange> m30524z0(CharSequence charSequence, final char[] cArr, int i10, final boolean z10, int i11) {
        m30459J0(i11);
        return new C7296c(charSequence, i10, i11, new Function2() { // from class: kotlin.text.y
            @Override // p638kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return StringsKt__StringsKt.m30453D0(cArr, z10, (CharSequence) obj, ((Integer) obj2).intValue());
            }
        });
    }
}
