package mv;

import com.github.luben.zstd.BuildConfig;
import cw.C3487a;
import java.net.MalformedURLException;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.URL;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p317nv.C9054l;
import p317nv.C9056n;
import p638kotlin.Metadata;
import p638kotlin.collections.C7220p;
import p638kotlin.collections.C7222q;
import p638kotlin.jvm.internal.DefaultConstructorMarker;
import p638kotlin.jvm.internal.Intrinsics;
import p638kotlin.ranges.C7282a;
import p638kotlin.ranges.C7285d;
import p638kotlin.text.C7297c0;
import p638kotlin.text.C7318x;
import p638kotlin.text.Regex;
import p638kotlin.text.StringsKt;

/* JADX INFO: renamed from: mv.z */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m29991d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\"\u0018\u0000  2\u00020\u0001:\u0002+.Bc\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00020\t\u0012\u0010\u0010\u000b\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0018\u00010\t\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\r\u001a\u00020\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\u0010H\u0007¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0014\u001a\u00020\u0013H\u0007¢\u0006\u0004\b\u0014\u0010\u0015J\u0015\u0010\u0017\u001a\u00020\u00022\u0006\u0010\u0016\u001a\u00020\u0007¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u0019\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0016\u001a\u00020\u0007¢\u0006\u0004\b\u0019\u0010\u0018J\r\u0010\u001a\u001a\u00020\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001d\u001a\u0004\u0018\u00010\u00002\u0006\u0010\u001c\u001a\u00020\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\r\u0010 \u001a\u00020\u001f¢\u0006\u0004\b \u0010!J\u0017\u0010\"\u001a\u0004\u0018\u00010\u001f2\u0006\u0010\u001c\u001a\u00020\u0002¢\u0006\u0004\b\"\u0010#J\u001a\u0010&\u001a\u00020%2\b\u0010$\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b&\u0010'J\u000f\u0010(\u001a\u00020\u0007H\u0016¢\u0006\u0004\b(\u0010)J\u000f\u0010*\u001a\u00020\u0002H\u0016¢\u0006\u0004\b*\u0010\u001bR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b+\u0010,\u001a\u0004\b-\u0010\u001bR\u0017\u0010\u0004\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b.\u0010,\u001a\u0004\b\u0004\u0010\u001bR\u0017\u0010\u0005\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b/\u0010,\u001a\u0004\b\u0005\u0010\u001bR\u0017\u0010\u0006\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b0\u0010,\u001a\u0004\b1\u0010\u001bR\u0017\u0010\b\u001a\u00020\u00078\u0007¢\u0006\f\n\u0004\b2\u00103\u001a\u0004\b4\u0010)R\u001d\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00020\t8\u0007¢\u0006\f\n\u0004\b5\u00106\u001a\u0004\b7\u00108R\u001e\u0010\u000b\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0018\u00010\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b9\u00106R\u0019\u0010\f\u001a\u0004\u0018\u00010\u00028\u0007¢\u0006\f\n\u0004\b1\u0010,\u001a\u0004\b\f\u0010\u001bR\u0014\u0010\r\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b:\u0010,R\u0011\u0010<\u001a\u00020%8F¢\u0006\u0006\u001a\u0004\b:\u0010;R\u0011\u0010=\u001a\u00020\u00028G¢\u0006\u0006\u001a\u0004\b5\u0010\u001bR\u0011\u0010>\u001a\u00020\u00028G¢\u0006\u0006\u001a\u0004\b.\u0010\u001bR\u0011\u0010?\u001a\u00020\u00028G¢\u0006\u0006\u001a\u0004\b/\u0010\u001bR\u0017\u0010@\u001a\b\u0012\u0004\u0012\u00020\u00020\t8G¢\u0006\u0006\u001a\u0004\b0\u00108R\u0013\u0010A\u001a\u0004\u0018\u00010\u00028G¢\u0006\u0006\u001a\u0004\b2\u0010\u001bR\u0013\u0010C\u001a\u0004\u0018\u00010\u00028G¢\u0006\u0006\u001a\u0004\bB\u0010\u001bR\u0011\u0010E\u001a\u00020\u00078G¢\u0006\u0006\u001a\u0004\bD\u0010)R\u0013\u0010F\u001a\u0004\u0018\u00010\u00028G¢\u0006\u0006\u001a\u0004\b+\u0010\u001b¨\u0006G"}, m29992d2 = {"Lmv/z;", BuildConfig.FLAVOR, BuildConfig.FLAVOR, "scheme", "username", "password", "host", BuildConfig.FLAVOR, "port", BuildConfig.FLAVOR, "pathSegments", "queryNamesAndValues", "fragment", "url", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/util/List;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;)V", "Ljava/net/URL;", "v", "()Ljava/net/URL;", "Ljava/net/URI;", "u", "()Ljava/net/URI;", "index", "o", "(I)Ljava/lang/String;", "p", "r", "()Ljava/lang/String;", "link", "s", "(Ljava/lang/String;)Lmv/z;", "Lmv/z$a;", "j", "()Lmv/z$a;", "k", "(Ljava/lang/String;)Lmv/z$a;", "other", BuildConfig.FLAVOR, "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "toString", "a", "Ljava/lang/String;", "t", "b", "c", "d", "h", "e", "I", "m", "f", "Ljava/util/List;", "l", "()Ljava/util/List;", "g", "i", "()Z", "isHttps", "encodedUsername", "encodedPassword", "encodedPath", "encodedPathSegments", "encodedQuery", "n", "query", "q", "querySize", "encodedFragment", "okhttp"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C8423z {

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final String scheme;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final String username;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final String password;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final String host;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final int port;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final List<String> pathSegments;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    @Nullable
    public final List<String> queryNamesAndValues;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    @Nullable
    public final String fragment;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final String url;

    /* JADX INFO: renamed from: mv.z$a */
    @Metadata(m29991d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010!\n\u0002\b \n\u0002\u0018\u0002\n\u0002\b#\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0006J%\u0010\r\u001a\u00020\f*\b\u0012\u0004\u0012\u00020\b0\u00072\n\u0010\u000b\u001a\u00060\tj\u0002`\nH\u0002¢\u0006\u0004\b\r\u0010\u000eJ'\u0010\u0012\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\u00042\u0006\u0010\u0011\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J7\u0010\u0018\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\b2\u0006\u0010\u0014\u001a\u00020\u00042\u0006\u0010\u0011\u001a\u00020\u00042\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0017\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\fH\u0002¢\u0006\u0004\b\u001a\u0010\u0003J\u0017\u0010\u001b\u001a\u00020\u00152\u0006\u0010\u000f\u001a\u00020\bH\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010\u001d\u001a\u00020\u00152\u0006\u0010\u000f\u001a\u00020\bH\u0002¢\u0006\u0004\b\u001d\u0010\u001cJ\u001b\u0010\u001f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u001e*\u00020\bH\u0002¢\u0006\u0004\b\u001f\u0010 J'\u0010!\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\b2\u0006\u0010\u0014\u001a\u00020\u00042\u0006\u0010\u0011\u001a\u00020\u0004H\u0002¢\u0006\u0004\b!\u0010\"J#\u0010#\u001a\u00020\u0004*\u00020\b2\u0006\u0010\u0014\u001a\u00020\u00042\u0006\u0010\u0011\u001a\u00020\u0004H\u0002¢\u0006\u0004\b#\u0010\"J'\u0010$\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\b2\u0006\u0010\u0014\u001a\u00020\u00042\u0006\u0010\u0011\u001a\u00020\u0004H\u0002¢\u0006\u0004\b$\u0010\"J'\u0010%\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\b2\u0006\u0010\u0014\u001a\u00020\u00042\u0006\u0010\u0011\u001a\u00020\u0004H\u0002¢\u0006\u0004\b%\u0010\"J\u0015\u0010'\u001a\u00020\u00002\u0006\u0010&\u001a\u00020\b¢\u0006\u0004\b'\u0010(J\u0015\u0010*\u001a\u00020\u00002\u0006\u0010)\u001a\u00020\b¢\u0006\u0004\b*\u0010(J\u0015\u0010,\u001a\u00020\u00002\u0006\u0010+\u001a\u00020\b¢\u0006\u0004\b,\u0010(J\u0015\u0010.\u001a\u00020\u00002\u0006\u0010-\u001a\u00020\b¢\u0006\u0004\b.\u0010(J\u0015\u00100\u001a\u00020\u00002\u0006\u0010/\u001a\u00020\u0004¢\u0006\u0004\b0\u00101J\u0017\u00103\u001a\u00020\u00002\b\u00102\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b3\u0010(J\u0017\u00105\u001a\u00020\u00002\b\u00104\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b5\u0010(J\u001f\u00108\u001a\u00020\u00002\u0006\u00106\u001a\u00020\b2\b\u00107\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b8\u00109J\u001f\u0010<\u001a\u00020\u00002\u0006\u0010:\u001a\u00020\b2\b\u0010;\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b<\u00109J\u000f\u0010=\u001a\u00020\u0000H\u0000¢\u0006\u0004\b=\u0010>J\r\u0010@\u001a\u00020?¢\u0006\u0004\b@\u0010AJ\u000f\u0010B\u001a\u00020\bH\u0016¢\u0006\u0004\bB\u0010CJ!\u0010E\u001a\u00020\u00002\b\u0010D\u001a\u0004\u0018\u00010?2\u0006\u0010\u000f\u001a\u00020\bH\u0000¢\u0006\u0004\bE\u0010FR$\u0010&\u001a\u0004\u0018\u00010\b8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b<\u0010G\u001a\u0004\bH\u0010C\"\u0004\bI\u0010JR\"\u0010M\u001a\u00020\b8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b8\u0010G\u001a\u0004\bK\u0010C\"\u0004\bL\u0010JR\"\u0010P\u001a\u00020\b8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b@\u0010G\u001a\u0004\bN\u0010C\"\u0004\bO\u0010JR$\u0010-\u001a\u0004\u0018\u00010\b8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010G\u001a\u0004\bQ\u0010C\"\u0004\bR\u0010JR\"\u0010/\u001a\u00020\u00048\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b5\u0010S\u001a\u0004\bT\u0010\u0006\"\u0004\bU\u0010VR \u0010Z\u001a\b\u0012\u0004\u0012\u00020\b0\u001e8\u0000X\u0080\u0004¢\u0006\f\n\u0004\bW\u0010X\u001a\u0004\bW\u0010YR,\u0010^\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\b\u0018\u00010\u001e8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b.\u0010X\u001a\u0004\b[\u0010Y\"\u0004\b\\\u0010]R$\u0010a\u001a\u0004\u0018\u00010\b8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010G\u001a\u0004\b_\u0010C\"\u0004\b`\u0010J¨\u0006b"}, m29992d2 = {"Lmv/z$a;", BuildConfig.FLAVOR, "<init>", "()V", BuildConfig.FLAVOR, "d", "()I", BuildConfig.FLAVOR, BuildConfig.FLAVOR, "Ljava/lang/StringBuilder;", "Lkotlin/text/StringBuilder;", "out", BuildConfig.FLAVOR, "C", "(Ljava/util/List;Ljava/lang/StringBuilder;)V", "input", "startPos", "limit", "s", "(Ljava/lang/String;II)V", "pos", BuildConfig.FLAVOR, "addTrailingSlash", "alreadyEncoded", "p", "(Ljava/lang/String;IIZZ)V", "m", "h", "(Ljava/lang/String;)Z", "i", BuildConfig.FLAVOR, "D", "(Ljava/lang/String;)Ljava/util/List;", "u", "(Ljava/lang/String;II)I", "B", "o", "k", "scheme", "t", "(Ljava/lang/String;)Lmv/z$a;", "username", "E", "password", "l", "host", "g", "port", "n", "(I)Lmv/z$a;", "query", "q", "encodedQuery", "e", "name", "value", "b", "(Ljava/lang/String;Ljava/lang/String;)Lmv/z$a;", "encodedName", "encodedValue", "a", "r", "()Lmv/z$a;", "Lmv/z;", "c", "()Lmv/z;", "toString", "()Ljava/lang/String;", "base", "j", "(Lmv/z;Ljava/lang/String;)Lmv/z$a;", "Ljava/lang/String;", "getScheme$okhttp", "A", "(Ljava/lang/String;)V", "getEncodedUsername$okhttp", "x", "encodedUsername", "getEncodedPassword$okhttp", "w", "encodedPassword", "getHost$okhttp", "y", "I", "getPort$okhttp", "z", "(I)V", "f", "Ljava/util/List;", "()Ljava/util/List;", "encodedPathSegments", "getEncodedQueryNamesAndValues$okhttp", "setEncodedQueryNamesAndValues$okhttp", "(Ljava/util/List;)V", "encodedQueryNamesAndValues", "getEncodedFragment$okhttp", "v", "encodedFragment", "okhttp"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
    public static final class a {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        @Nullable
        public String scheme;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata */
        @Nullable
        public String host;

        /* JADX INFO: renamed from: g, reason: from kotlin metadata */
        @Nullable
        public List<String> encodedQueryNamesAndValues;

        /* JADX INFO: renamed from: h, reason: from kotlin metadata */
        @Nullable
        public String encodedFragment;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        @NotNull
        public String encodedUsername = BuildConfig.FLAVOR;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        @NotNull
        public String encodedPassword = BuildConfig.FLAVOR;

        /* JADX INFO: renamed from: e, reason: from kotlin metadata */
        public int port = -1;

        /* JADX INFO: renamed from: f, reason: from kotlin metadata */
        @NotNull
        public final List<String> encodedPathSegments = C7220p.m30220p(BuildConfig.FLAVOR);

        /* JADX INFO: renamed from: A */
        public final void m34612A(@Nullable String str) {
            this.scheme = str;
        }

        /* JADX INFO: renamed from: B */
        public final int m34613B(String str, int i10, int i11) {
            int i12 = 0;
            while (i10 < i11) {
                char cCharAt = str.charAt(i10);
                if (cCharAt != '/' && cCharAt != '\\') {
                    break;
                }
                i12++;
                i10++;
            }
            return i12;
        }

        /* JADX INFO: renamed from: C */
        public final void m34614C(List<String> list, StringBuilder sb2) {
            int size = list.size();
            for (int i10 = 0; i10 < size; i10++) {
                sb2.append('/');
                sb2.append(list.get(i10));
            }
        }

        /* JADX INFO: renamed from: D */
        public final List<String> m34615D(String str) {
            ArrayList arrayList = new ArrayList();
            int i10 = 0;
            while (i10 <= str.length()) {
                String str2 = str;
                int iM0 = StringsKt.m30506m0(str2, '&', i10, false, 4, null);
                if (iM0 == -1) {
                    iM0 = str2.length();
                }
                int iM1 = StringsKt.m30506m0(str2, '=', i10, false, 4, null);
                if (iM1 == -1 || iM1 > iM0) {
                    String strSubstring = str2.substring(i10, iM0);
                    Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                    arrayList.add(strSubstring);
                    arrayList.add(null);
                } else {
                    String strSubstring2 = str2.substring(i10, iM1);
                    Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
                    arrayList.add(strSubstring2);
                    String strSubstring3 = str2.substring(iM1 + 1, iM0);
                    Intrinsics.checkNotNullExpressionValue(strSubstring3, "substring(...)");
                    arrayList.add(strSubstring3);
                }
                i10 = iM0 + 1;
                str = str2;
            }
            return arrayList;
        }

        @NotNull
        /* JADX INFO: renamed from: E */
        public final a m34616E(@NotNull String username) {
            Intrinsics.checkNotNullParameter(username, "username");
            this.encodedUsername = C3487a.m18548b(username, 0, 0, " \"':;<=>@[]^`{}|/\\?#", false, false, false, false, 123, null);
            return this;
        }

        @NotNull
        /* JADX INFO: renamed from: a */
        public final a m34617a(@NotNull String encodedName, @Nullable String encodedValue) {
            Intrinsics.checkNotNullParameter(encodedName, "encodedName");
            if (this.encodedQueryNamesAndValues == null) {
                this.encodedQueryNamesAndValues = new ArrayList();
            }
            List<String> list = this.encodedQueryNamesAndValues;
            Intrinsics.checkNotNull(list);
            list.add(C3487a.m18548b(encodedName, 0, 0, " \"'<>#&=", true, false, true, false, 83, null));
            List<String> list2 = this.encodedQueryNamesAndValues;
            Intrinsics.checkNotNull(list2);
            list2.add(encodedValue != null ? C3487a.m18548b(encodedValue, 0, 0, " \"'<>#&=", true, false, true, false, 83, null) : null);
            return this;
        }

        @NotNull
        /* JADX INFO: renamed from: b */
        public final a m34618b(@NotNull String name, @Nullable String value) {
            Intrinsics.checkNotNullParameter(name, "name");
            if (this.encodedQueryNamesAndValues == null) {
                this.encodedQueryNamesAndValues = new ArrayList();
            }
            List<String> list = this.encodedQueryNamesAndValues;
            Intrinsics.checkNotNull(list);
            list.add(C3487a.m18548b(name, 0, 0, " !\"#$&'(),/:;<=>?@[]\\^`{|}~", false, false, true, false, 91, null));
            List<String> list2 = this.encodedQueryNamesAndValues;
            Intrinsics.checkNotNull(list2);
            list2.add(value != null ? C3487a.m18548b(value, 0, 0, " !\"#$&'(),/:;<=>?@[]\\^`{|}~", false, false, true, false, 91, null) : null);
            return this;
        }

        @NotNull
        /* JADX INFO: renamed from: c */
        public final C8423z m34619c() {
            ArrayList arrayList;
            String str = this.scheme;
            if (str == null) {
                throw new IllegalStateException("scheme == null");
            }
            String strM18553g = C3487a.m18553g(this.encodedUsername, 0, 0, false, 7, null);
            String strM18553g2 = C3487a.m18553g(this.encodedPassword, 0, 0, false, 7, null);
            String str2 = this.host;
            if (str2 == null) {
                throw new IllegalStateException("host == null");
            }
            int iM34620d = m34620d();
            List<String> list = this.encodedPathSegments;
            ArrayList arrayList2 = new ArrayList(C7222q.m30228u(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                arrayList2.add(C3487a.m18553g((String) it.next(), 0, 0, false, 7, null));
            }
            List<String> list2 = this.encodedQueryNamesAndValues;
            if (list2 != null) {
                List<String> list3 = list2;
                ArrayList arrayList3 = new ArrayList(C7222q.m30228u(list3, 10));
                for (String str3 : list3) {
                    arrayList3.add(str3 != null ? C3487a.m18553g(str3, 0, 0, true, 3, null) : null);
                }
                arrayList = arrayList3;
            } else {
                arrayList = null;
            }
            String str4 = this.encodedFragment;
            return new C8423z(str, strM18553g, strM18553g2, str2, iM34620d, arrayList2, arrayList, str4 != null ? C3487a.m18553g(str4, 0, 0, false, 7, null) : null, toString(), null);
        }

        /* JADX INFO: renamed from: d */
        public final int m34620d() {
            int i10 = this.port;
            if (i10 != -1) {
                return i10;
            }
            Companion companion = C8423z.INSTANCE;
            String str = this.scheme;
            Intrinsics.checkNotNull(str);
            return companion.m34644b(str);
        }

        @NotNull
        /* JADX INFO: renamed from: e */
        public final a m34621e(@Nullable String encodedQuery) {
            String strM18548b;
            this.encodedQueryNamesAndValues = (encodedQuery == null || (strM18548b = C3487a.m18548b(encodedQuery, 0, 0, " \"'<>#", true, false, true, false, 83, null)) == null) ? null : m34615D(strM18548b);
            return this;
        }

        @NotNull
        /* JADX INFO: renamed from: f */
        public final List<String> m34622f() {
            return this.encodedPathSegments;
        }

        @NotNull
        /* JADX INFO: renamed from: g */
        public final a m34623g(@NotNull String host) {
            Intrinsics.checkNotNullParameter(host, "host");
            String strM36983k = C9054l.m36983k(C3487a.m18553g(host, 0, 0, false, 7, null));
            if (strM36983k != null) {
                this.host = strM36983k;
                return this;
            }
            throw new IllegalArgumentException("unexpected host: " + host);
        }

        /* JADX INFO: renamed from: h */
        public final boolean m34624h(String input) {
            return Intrinsics.m30301c(input, ".") || C7318x.m30622E(input, "%2e", true);
        }

        /* JADX INFO: renamed from: i */
        public final boolean m34625i(String input) {
            return Intrinsics.m30301c(input, "..") || C7318x.m30622E(input, "%2e.", true) || C7318x.m30622E(input, ".%2e", true) || C7318x.m30622E(input, "%2e%2e", true);
        }

        @NotNull
        /* JADX INFO: renamed from: j */
        public final a m34626j(@Nullable C8423z base, @NotNull String input) {
            int iM37003k;
            boolean z10;
            int i10;
            int i11;
            char c10;
            String input2 = input;
            Intrinsics.checkNotNullParameter(input2, "input");
            int iM37010r = C9056n.m37010r(input2, 0, 0, 3, null);
            int iM37012t = C9056n.m37012t(input2, iM37010r, 0, 2, null);
            int iM34637u = m34637u(input2, iM37010r, iM37012t);
            boolean z11 = true;
            if (iM34637u != -1) {
                if (C7318x.m30634Q(input2, "https:", iM37010r, true)) {
                    this.scheme = "https";
                    iM37010r += 6;
                } else {
                    if (!C7318x.m30634Q(input2, "http:", iM37010r, true)) {
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append("Expected URL scheme 'http' or 'https' but was '");
                        String strSubstring = input2.substring(0, iM34637u);
                        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                        sb2.append(strSubstring);
                        sb2.append('\'');
                        throw new IllegalArgumentException(sb2.toString());
                    }
                    this.scheme = "http";
                    iM37010r += 5;
                }
            } else {
                if (base == null) {
                    if (input2.length() > 6) {
                        input2 = C7297c0.m30545z1(input2, 6) + "...";
                    }
                    throw new IllegalArgumentException("Expected URL scheme 'http' or 'https' but no scheme was found for " + input2);
                }
                this.scheme = base.getScheme();
            }
            int iM34613B = m34613B(input2, iM37010r, iM37012t);
            char c11 = '?';
            char c12 = '#';
            if (iM34613B >= 2 || base == null || !Intrinsics.m30301c(base.getScheme(), this.scheme)) {
                boolean z12 = false;
                boolean z13 = false;
                int i12 = iM37010r + iM34613B;
                while (true) {
                    iM37003k = C9056n.m37003k(input2, "@/\\?#", i12, iM37012t);
                    byte bCharAt = iM37003k != iM37012t ? input2.charAt(iM37003k) : (byte) -1;
                    if (bCharAt == -1 || bCharAt == c12 || bCharAt == 47 || bCharAt == 92 || bCharAt == c11) {
                        break;
                    }
                    if (bCharAt == 64) {
                        if (z12) {
                            z10 = z11;
                            StringBuilder sb3 = new StringBuilder();
                            sb3.append(this.encodedPassword);
                            sb3.append("%40");
                            input2 = input;
                            i10 = iM37003k;
                            sb3.append(C3487a.m18548b(input2, i12, iM37003k, " \"':;<=>@[]^`{}|/\\?#", true, false, false, false, 112, null));
                            this.encodedPassword = sb3.toString();
                        } else {
                            int iM37002j = C9056n.m37002j(input2, ':', i12, iM37003k);
                            z10 = z11;
                            String strM18548b = C3487a.m18548b(input2, i12, iM37002j, " \"':;<=>@[]^`{}|/\\?#", true, false, false, false, 112, null);
                            if (z13) {
                                strM18548b = this.encodedUsername + "%40" + strM18548b;
                            }
                            this.encodedUsername = strM18548b;
                            if (iM37002j != iM37003k) {
                                i11 = iM37003k;
                                this.encodedPassword = C3487a.m18548b(input, iM37002j + 1, i11, " \"':;<=>@[]^`{}|/\\?#", true, false, false, false, 112, null);
                                z12 = z10;
                            } else {
                                i11 = iM37003k;
                            }
                            input2 = input;
                            i10 = i11;
                            z13 = z10;
                        }
                        i12 = i10 + 1;
                        z11 = z10;
                        c12 = '#';
                        c11 = '?';
                    }
                }
                int iM34631o = m34631o(input2, i12, iM37003k);
                int i13 = iM34631o + 1;
                if (i13 < iM37003k) {
                    this.host = C9054l.m36983k(C3487a.m18553g(input2, i12, iM34631o, false, 4, null));
                    int iM34627k = m34627k(input2, i13, iM37003k);
                    this.port = iM34627k;
                    if (iM34627k == -1) {
                        StringBuilder sb4 = new StringBuilder();
                        sb4.append("Invalid URL port: \"");
                        String strSubstring2 = input2.substring(i13, iM37003k);
                        Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
                        sb4.append(strSubstring2);
                        sb4.append('\"');
                        throw new IllegalArgumentException(sb4.toString().toString());
                    }
                } else {
                    this.host = C9054l.m36983k(C3487a.m18553g(input2, i12, iM34631o, false, 4, null));
                    Companion companion = C8423z.INSTANCE;
                    String str = this.scheme;
                    Intrinsics.checkNotNull(str);
                    this.port = companion.m34644b(str);
                }
                if (this.host == null) {
                    StringBuilder sb5 = new StringBuilder();
                    sb5.append("Invalid URL host: \"");
                    String strSubstring3 = input2.substring(i12, iM34631o);
                    Intrinsics.checkNotNullExpressionValue(strSubstring3, "substring(...)");
                    sb5.append(strSubstring3);
                    sb5.append('\"');
                    throw new IllegalArgumentException(sb5.toString().toString());
                }
                iM37010r = iM37003k;
            } else {
                this.encodedUsername = base.m34596f();
                this.encodedPassword = base.m34592b();
                this.host = base.getHost();
                this.port = base.getPort();
                this.encodedPathSegments.clear();
                this.encodedPathSegments.addAll(base.m34594d());
                if (iM37010r == iM37012t || input2.charAt(iM37010r) == '#') {
                    m34621e(base.m34595e());
                }
            }
            int iM37003k2 = C9056n.m37003k(input2, "?#", iM37010r, iM37012t);
            m34635s(input2, iM37010r, iM37003k2);
            if (iM37003k2 >= iM37012t || input2.charAt(iM37003k2) != '?') {
                c10 = '#';
            } else {
                c10 = '#';
                int iM37002j2 = C9056n.m37002j(input2, '#', iM37003k2, iM37012t);
                this.encodedQueryNamesAndValues = m34615D(C3487a.m18548b(input2, iM37003k2 + 1, iM37002j2, " \"'<>#", true, false, true, false, 80, null));
                iM37003k2 = iM37002j2;
            }
            if (iM37003k2 < iM37012t && input2.charAt(iM37003k2) == c10) {
                this.encodedFragment = C3487a.m18548b(input2, iM37003k2 + 1, iM37012t, BuildConfig.FLAVOR, true, false, false, true, 48, null);
            }
            return this;
        }

        /* JADX INFO: renamed from: k */
        public final int m34627k(String input, int pos, int limit) {
            try {
                int i10 = Integer.parseInt(C3487a.m18548b(input, pos, limit, BuildConfig.FLAVOR, false, false, false, false, 120, null));
                if (1 > i10 || i10 >= 65536) {
                    return -1;
                }
                return i10;
            } catch (NumberFormatException unused) {
            }
        }

        @NotNull
        /* JADX INFO: renamed from: l */
        public final a m34628l(@NotNull String password) {
            Intrinsics.checkNotNullParameter(password, "password");
            this.encodedPassword = C3487a.m18548b(password, 0, 0, " \"':;<=>@[]^`{}|/\\?#", false, false, false, false, 123, null);
            return this;
        }

        /* JADX INFO: renamed from: m */
        public final void m34629m() {
            List<String> list = this.encodedPathSegments;
            if (list.remove(list.size() - 1).length() != 0 || this.encodedPathSegments.isEmpty()) {
                this.encodedPathSegments.add(BuildConfig.FLAVOR);
            } else {
                List<String> list2 = this.encodedPathSegments;
                list2.set(list2.size() - 1, BuildConfig.FLAVOR);
            }
        }

        @NotNull
        /* JADX INFO: renamed from: n */
        public final a m34630n(int port) {
            if (1 <= port && port < 65536) {
                this.port = port;
                return this;
            }
            throw new IllegalArgumentException(("unexpected port: " + port).toString());
        }

        /* JADX INFO: renamed from: o */
        public final int m34631o(String input, int pos, int limit) {
            while (pos < limit) {
                char cCharAt = input.charAt(pos);
                if (cCharAt == ':') {
                    return pos;
                }
                if (cCharAt == '[') {
                    do {
                        pos++;
                        if (pos >= limit) {
                            break;
                        }
                    } while (input.charAt(pos) != ']');
                }
                pos++;
            }
            return limit;
        }

        /* JADX INFO: renamed from: p */
        public final void m34632p(String input, int pos, int limit, boolean addTrailingSlash, boolean alreadyEncoded) {
            String strM18548b = C3487a.m18548b(input, pos, limit, " \"<>^`{}|/\\?#", alreadyEncoded, false, false, false, 112, null);
            if (m34624h(strM18548b)) {
                return;
            }
            if (m34625i(strM18548b)) {
                m34629m();
                return;
            }
            List<String> list = this.encodedPathSegments;
            if (list.get(list.size() - 1).length() == 0) {
                List<String> list2 = this.encodedPathSegments;
                list2.set(list2.size() - 1, strM18548b);
            } else {
                this.encodedPathSegments.add(strM18548b);
            }
            if (addTrailingSlash) {
                this.encodedPathSegments.add(BuildConfig.FLAVOR);
            }
        }

        @NotNull
        /* JADX INFO: renamed from: q */
        public final a m34633q(@Nullable String query) {
            String strM18548b;
            this.encodedQueryNamesAndValues = (query == null || (strM18548b = C3487a.m18548b(query, 0, 0, " \"'<>#", false, false, true, false, 91, null)) == null) ? null : m34615D(strM18548b);
            return this;
        }

        @NotNull
        /* JADX INFO: renamed from: r */
        public final a m34634r() {
            String str = this.host;
            this.host = str != null ? new Regex("[\"<>^`{|}]").replace(str, BuildConfig.FLAVOR) : null;
            int size = this.encodedPathSegments.size();
            for (int i10 = 0; i10 < size; i10++) {
                List<String> list = this.encodedPathSegments;
                list.set(i10, C3487a.m18548b(list.get(i10), 0, 0, "[]", true, true, false, false, 99, null));
            }
            List<String> list2 = this.encodedQueryNamesAndValues;
            if (list2 != null) {
                int size2 = list2.size();
                for (int i11 = 0; i11 < size2; i11++) {
                    String str2 = list2.get(i11);
                    list2.set(i11, str2 != null ? C3487a.m18548b(str2, 0, 0, "\\^`{|}", true, true, true, false, 67, null) : null);
                }
            }
            String str3 = this.encodedFragment;
            this.encodedFragment = str3 != null ? C3487a.m18548b(str3, 0, 0, " \"#<>\\^`{|}", true, true, false, true, 35, null) : null;
            return this;
        }

        /* JADX INFO: renamed from: s */
        public final void m34635s(String input, int startPos, int limit) {
            if (startPos == limit) {
                return;
            }
            char cCharAt = input.charAt(startPos);
            if (cCharAt == '/' || cCharAt == '\\') {
                this.encodedPathSegments.clear();
                this.encodedPathSegments.add(BuildConfig.FLAVOR);
                startPos++;
            } else {
                List<String> list = this.encodedPathSegments;
                list.set(list.size() - 1, BuildConfig.FLAVOR);
            }
            int i10 = startPos;
            while (i10 < limit) {
                int iM37003k = C9056n.m37003k(input, "/\\", i10, limit);
                boolean z10 = iM37003k < limit;
                input = input;
                m34632p(input, i10, iM37003k, z10, true);
                i10 = z10 ? iM37003k + 1 : iM37003k;
            }
        }

        @NotNull
        /* JADX INFO: renamed from: t */
        public final a m34636t(@NotNull String scheme) {
            Intrinsics.checkNotNullParameter(scheme, "scheme");
            if (C7318x.m30622E(scheme, "http", true)) {
                this.scheme = "http";
                return this;
            }
            if (C7318x.m30622E(scheme, "https", true)) {
                this.scheme = "https";
                return this;
            }
            throw new IllegalArgumentException("unexpected scheme: " + scheme);
        }

        /* JADX WARN: Code duplicated, block: B:29:0x0085  */
        @NotNull
        public String toString() {
            StringBuilder sb2 = new StringBuilder();
            String str = this.scheme;
            if (str != null) {
                sb2.append(str);
                sb2.append("://");
            } else {
                sb2.append("//");
            }
            if (this.encodedUsername.length() > 0 || this.encodedPassword.length() > 0) {
                sb2.append(this.encodedUsername);
                if (this.encodedPassword.length() > 0) {
                    sb2.append(':');
                    sb2.append(this.encodedPassword);
                }
                sb2.append('@');
            }
            String str2 = this.host;
            if (str2 != null) {
                Intrinsics.checkNotNull(str2);
                if (StringsKt.m30480Z(str2, ':', false, 2, null)) {
                    sb2.append('[');
                    sb2.append(this.host);
                    sb2.append(']');
                } else {
                    sb2.append(this.host);
                }
            }
            if (this.port != -1 || this.scheme != null) {
                int iM34620d = m34620d();
                String str3 = this.scheme;
                if (str3 != null) {
                    Companion companion = C8423z.INSTANCE;
                    Intrinsics.checkNotNull(str3);
                    if (iM34620d != companion.m34644b(str3)) {
                        sb2.append(':');
                        sb2.append(iM34620d);
                    }
                } else {
                    sb2.append(':');
                    sb2.append(iM34620d);
                }
            }
            m34614C(this.encodedPathSegments, sb2);
            if (this.encodedQueryNamesAndValues != null) {
                sb2.append('?');
                Companion companion2 = C8423z.INSTANCE;
                List<String> list = this.encodedQueryNamesAndValues;
                Intrinsics.checkNotNull(list);
                companion2.m34647e(list, sb2);
            }
            if (this.encodedFragment != null) {
                sb2.append('#');
                sb2.append(this.encodedFragment);
            }
            return sb2.toString();
        }

        /* JADX INFO: renamed from: u */
        public final int m34637u(String input, int pos, int limit) {
            if (limit - pos < 2) {
                return -1;
            }
            char cCharAt = input.charAt(pos);
            if ((Intrinsics.m30304f(cCharAt, 97) >= 0 && Intrinsics.m30304f(cCharAt, 122) <= 0) || (Intrinsics.m30304f(cCharAt, 65) >= 0 && Intrinsics.m30304f(cCharAt, 90) <= 0)) {
                while (true) {
                    pos++;
                    if (pos >= limit) {
                        break;
                    }
                    char cCharAt2 = input.charAt(pos);
                    if ('a' > cCharAt2 || cCharAt2 >= '{') {
                        if ('A' > cCharAt2 || cCharAt2 >= '[') {
                            if ('0' > cCharAt2 || cCharAt2 >= ':') {
                                if (cCharAt2 != '+' && cCharAt2 != '-' && cCharAt2 != '.') {
                                    if (cCharAt2 == ':') {
                                        return pos;
                                    }
                                }
                            }
                        }
                    }
                }
            }
            return -1;
        }

        /* JADX INFO: renamed from: v */
        public final void m34638v(@Nullable String str) {
            this.encodedFragment = str;
        }

        /* JADX INFO: renamed from: w */
        public final void m34639w(@NotNull String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            this.encodedPassword = str;
        }

        /* JADX INFO: renamed from: x */
        public final void m34640x(@NotNull String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            this.encodedUsername = str;
        }

        /* JADX INFO: renamed from: y */
        public final void m34641y(@Nullable String str) {
            this.host = str;
        }

        /* JADX INFO: renamed from: z */
        public final void m34642z(int i10) {
            this.port = i10;
        }
    }

    /* JADX INFO: renamed from: mv.z$b, reason: from kotlin metadata */
    @Metadata(m29991d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bJ\u0013\u0010\n\u001a\u00020\t*\u00020\u0004H\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u0015\u0010\f\u001a\u0004\u0018\u00010\t*\u00020\u0004H\u0007¢\u0006\u0004\b\f\u0010\u000bJ'\u0010\u0012\u001a\u00020\u0011*\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\r2\n\u0010\u0010\u001a\u00060\u000ej\u0002`\u000fH\u0002¢\u0006\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, m29992d2 = {"Lmv/z$b;", BuildConfig.FLAVOR, "<init>", "()V", BuildConfig.FLAVOR, "scheme", BuildConfig.FLAVOR, "b", "(Ljava/lang/String;)I", "Lmv/z;", "c", "(Ljava/lang/String;)Lmv/z;", "d", BuildConfig.FLAVOR, "Ljava/lang/StringBuilder;", "Lkotlin/text/StringBuilder;", "out", BuildConfig.FLAVOR, "e", "(Ljava/util/List;Ljava/lang/StringBuilder;)V", "okhttp"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: b */
        public final int m34644b(@NotNull String scheme) {
            Intrinsics.checkNotNullParameter(scheme, "scheme");
            if (Intrinsics.m30301c(scheme, "http")) {
                return 80;
            }
            return Intrinsics.m30301c(scheme, "https") ? 443 : -1;
        }

        @NotNull
        /* JADX INFO: renamed from: c */
        public final C8423z m34645c(@NotNull String str) {
            Intrinsics.checkNotNullParameter(str, "<this>");
            return new a().m34626j(null, str).m34619c();
        }

        @Nullable
        /* JADX INFO: renamed from: d */
        public final C8423z m34646d(@NotNull String str) {
            Intrinsics.checkNotNullParameter(str, "<this>");
            try {
                return m34645c(str);
            } catch (IllegalArgumentException unused) {
                return null;
            }
        }

        /* JADX INFO: renamed from: e */
        public final void m34647e(List<String> list, StringBuilder sb2) {
            C7282a c7282aM30421p = C7285d.m30421p(C7285d.m30422q(0, list.size()), 2);
            int first = c7282aM30421p.getFirst();
            int last = c7282aM30421p.getLast();
            int step = c7282aM30421p.getStep();
            if ((step <= 0 || first > last) && (step >= 0 || last > first)) {
                return;
            }
            while (true) {
                String str = list.get(first);
                String str2 = list.get(first + 1);
                if (first > 0) {
                    sb2.append('&');
                }
                sb2.append(str);
                if (str2 != null) {
                    sb2.append('=');
                    sb2.append(str2);
                }
                if (first == last) {
                    return;
                } else {
                    first += step;
                }
            }
        }

        public Companion() {
        }
    }

    public /* synthetic */ C8423z(String str, String str2, String str3, String str4, int i10, List list, List list2, String str5, String str6, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, str4, i10, list, list2, str5, str6);
    }

    @NotNull
    /* JADX INFO: renamed from: g */
    public static final C8423z m34590g(@NotNull String str) {
        return INSTANCE.m34645c(str);
    }

    @Nullable
    /* JADX INFO: renamed from: a */
    public final String m34591a() {
        if (this.fragment == null) {
            return null;
        }
        String strSubstring = this.url.substring(StringsKt.m30506m0(this.url, '#', 0, false, 6, null) + 1);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        return strSubstring;
    }

    @NotNull
    /* JADX INFO: renamed from: b */
    public final String m34592b() {
        if (this.password.length() == 0) {
            return BuildConfig.FLAVOR;
        }
        String strSubstring = this.url.substring(StringsKt.m30506m0(this.url, ':', this.scheme.length() + 3, false, 4, null) + 1, StringsKt.m30506m0(this.url, '@', 0, false, 6, null));
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        return strSubstring;
    }

    @NotNull
    /* JADX INFO: renamed from: c */
    public final String m34593c() {
        int iM0 = StringsKt.m30506m0(this.url, '/', this.scheme.length() + 3, false, 4, null);
        String str = this.url;
        String strSubstring = this.url.substring(iM0, C9056n.m37003k(str, "?#", iM0, str.length()));
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        return strSubstring;
    }

    @NotNull
    /* JADX INFO: renamed from: d */
    public final List<String> m34594d() {
        int iM0 = StringsKt.m30506m0(this.url, '/', this.scheme.length() + 3, false, 4, null);
        String str = this.url;
        int iM37003k = C9056n.m37003k(str, "?#", iM0, str.length());
        ArrayList arrayList = new ArrayList();
        while (iM0 < iM37003k) {
            int i10 = iM0 + 1;
            int iM37002j = C9056n.m37002j(this.url, '/', i10, iM37003k);
            String strSubstring = this.url.substring(i10, iM37002j);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            arrayList.add(strSubstring);
            iM0 = iM37002j;
        }
        return arrayList;
    }

    @Nullable
    /* JADX INFO: renamed from: e */
    public final String m34595e() {
        if (this.queryNamesAndValues == null) {
            return null;
        }
        int iM0 = StringsKt.m30506m0(this.url, '?', 0, false, 6, null) + 1;
        String str = this.url;
        String strSubstring = this.url.substring(iM0, C9056n.m37002j(str, '#', iM0, str.length()));
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        return strSubstring;
    }

    public boolean equals(@Nullable Object other) {
        return (other instanceof C8423z) && Intrinsics.m30301c(((C8423z) other).url, this.url);
    }

    @NotNull
    /* JADX INFO: renamed from: f */
    public final String m34596f() {
        if (this.username.length() == 0) {
            return BuildConfig.FLAVOR;
        }
        int length = this.scheme.length() + 3;
        String str = this.url;
        String strSubstring = this.url.substring(length, C9056n.m37003k(str, ":@", length, str.length()));
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        return strSubstring;
    }

    @NotNull
    /* JADX INFO: renamed from: h, reason: from getter */
    public final String getHost() {
        return this.host;
    }

    public int hashCode() {
        return this.url.hashCode();
    }

    /* JADX INFO: renamed from: i */
    public final boolean m34598i() {
        return Intrinsics.m30301c(this.scheme, "https");
    }

    @NotNull
    /* JADX INFO: renamed from: j */
    public final a m34599j() {
        a aVar = new a();
        aVar.m34612A(this.scheme);
        aVar.m34640x(m34596f());
        aVar.m34639w(m34592b());
        aVar.m34641y(this.host);
        aVar.m34642z(this.port != INSTANCE.m34644b(this.scheme) ? this.port : -1);
        aVar.m34622f().clear();
        aVar.m34622f().addAll(m34594d());
        aVar.m34621e(m34595e());
        aVar.m34638v(m34591a());
        return aVar;
    }

    @Nullable
    /* JADX INFO: renamed from: k */
    public final a m34600k(@NotNull String link) {
        Intrinsics.checkNotNullParameter(link, "link");
        try {
            return new a().m34626j(this, link);
        } catch (IllegalArgumentException unused) {
            return null;
        }
    }

    @NotNull
    /* JADX INFO: renamed from: l */
    public final List<String> m34601l() {
        return this.pathSegments;
    }

    /* JADX INFO: renamed from: m, reason: from getter */
    public final int getPort() {
        return this.port;
    }

    @Nullable
    /* JADX INFO: renamed from: n */
    public final String m34603n() {
        if (this.queryNamesAndValues == null) {
            return null;
        }
        StringBuilder sb2 = new StringBuilder();
        INSTANCE.m34647e(this.queryNamesAndValues, sb2);
        return sb2.toString();
    }

    @NotNull
    /* JADX INFO: renamed from: o */
    public final String m34604o(int index) {
        List<String> list = this.queryNamesAndValues;
        if (list == null) {
            throw new IndexOutOfBoundsException();
        }
        String str = list.get(index * 2);
        Intrinsics.checkNotNull(str);
        return str;
    }

    @Nullable
    /* JADX INFO: renamed from: p */
    public final String m34605p(int index) {
        List<String> list = this.queryNamesAndValues;
        if (list != null) {
            return list.get((index * 2) + 1);
        }
        throw new IndexOutOfBoundsException();
    }

    /* JADX INFO: renamed from: q */
    public final int m34606q() {
        List<String> list = this.queryNamesAndValues;
        if (list != null) {
            return list.size() / 2;
        }
        return 0;
    }

    @NotNull
    /* JADX INFO: renamed from: r */
    public final String m34607r() {
        a aVarM34600k = m34600k("/...");
        Intrinsics.checkNotNull(aVarM34600k);
        return aVarM34600k.m34616E(BuildConfig.FLAVOR).m34628l(BuildConfig.FLAVOR).m34619c().getUrl();
    }

    @Nullable
    /* JADX INFO: renamed from: s */
    public final C8423z m34608s(@NotNull String link) {
        Intrinsics.checkNotNullParameter(link, "link");
        a aVarM34600k = m34600k(link);
        if (aVarM34600k != null) {
            return aVarM34600k.m34619c();
        }
        return null;
    }

    @NotNull
    /* JADX INFO: renamed from: t, reason: from getter */
    public final String getScheme() {
        return this.scheme;
    }

    @NotNull
    /* JADX INFO: renamed from: toString, reason: from getter */
    public String getUrl() {
        return this.url;
    }

    @NotNull
    /* JADX INFO: renamed from: u */
    public final URI m34610u() {
        String string = m34599j().m34634r().toString();
        try {
            return new URI(string);
        } catch (URISyntaxException e10) {
            try {
                URI uriCreate = URI.create(new Regex("[\\u0000-\\u001F\\u007F-\\u009F\\p{javaWhitespace}]").replace(string, BuildConfig.FLAVOR));
                Intrinsics.checkNotNull(uriCreate);
                return uriCreate;
            } catch (Exception unused) {
                throw new RuntimeException(e10);
            }
        }
    }

    @NotNull
    /* JADX INFO: renamed from: v */
    public final URL m34611v() {
        try {
            return new URL(this.url);
        } catch (MalformedURLException e10) {
            throw new RuntimeException(e10);
        }
    }

    public C8423z(String str, String str2, String str3, String str4, int i10, List<String> list, List<String> list2, String str5, String str6) {
        this.scheme = str;
        this.username = str2;
        this.password = str3;
        this.host = str4;
        this.port = i10;
        this.pathSegments = list;
        this.queryNamesAndValues = list2;
        this.fragment = str5;
        this.url = str6;
    }
}
