package mv;

import aw.C1066c;
import com.github.luben.zstd.BuildConfig;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.GregorianCalendar;
import java.util.List;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.codehaus.mojo.animal_sniffer.IgnoreJRERequirement;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p317nv.C9054l;
import p317nv.C9056n;
import p317nv.C9059q;
import p638kotlin.Metadata;
import p638kotlin.collections.C7220p;
import p638kotlin.jvm.internal.DefaultConstructorMarker;
import p638kotlin.jvm.internal.Intrinsics;
import p638kotlin.text.C7318x;
import p638kotlin.text.Regex;
import p638kotlin.text.StringsKt;
import sv.C11122c;

/* JADX INFO: renamed from: mv.n */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m29991d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u0017\u0018\u0000 *2\u00020\u0001:\u0001\u001cB[\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\u0006\u0010\b\u001a\u00020\u0002\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\u000b\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\t\u0012\u0006\u0010\r\u001a\u00020\t\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0012\u001a\u00020\t2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0015\u001a\u00020\u0014H\u0017¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u001a\u001a\u00020\u00022\u0006\u0010\u0019\u001a\u00020\tH\u0000¢\u0006\u0004\b\u001a\u0010\u001bR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u0018R\u0017\u0010\u0004\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u001f\u0010\u001d\u001a\u0004\b \u0010\u0018R\u0017\u0010\u0006\u001a\u00020\u00058\u0007¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b\u0006\u0010#R\u0017\u0010\u0007\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b$\u0010\u001d\u001a\u0004\b\u0007\u0010\u0018R\u0017\u0010\b\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u001e\u0010\u001d\u001a\u0004\b\b\u0010\u0018R\u0017\u0010\n\u001a\u00020\t8\u0007¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b\n\u0010'R\u0017\u0010\u000b\u001a\u00020\t8\u0007¢\u0006\f\n\u0004\b\u001a\u0010&\u001a\u0004\b\u000b\u0010'R\u0017\u0010\f\u001a\u00020\t8\u0007¢\u0006\f\n\u0004\b \u0010&\u001a\u0004\b\f\u0010'R\u0017\u0010\r\u001a\u00020\t8\u0007¢\u0006\f\n\u0004\b(\u0010&\u001a\u0004\b\r\u0010'R\u0019\u0010\u000e\u001a\u0004\u0018\u00010\u00028\u0007¢\u0006\f\n\u0004\b)\u0010\u001d\u001a\u0004\b\u000e\u0010\u0018¨\u0006+"}, m29992d2 = {"Lmv/n;", BuildConfig.FLAVOR, BuildConfig.FLAVOR, "name", "value", BuildConfig.FLAVOR, "expiresAt", "domain", "path", BuildConfig.FLAVOR, "secure", "httpOnly", "persistent", "hostOnly", "sameSite", "<init>", "(Ljava/lang/String;Ljava/lang/String;JLjava/lang/String;Ljava/lang/String;ZZZZLjava/lang/String;)V", "other", "equals", "(Ljava/lang/Object;)Z", BuildConfig.FLAVOR, "hashCode", "()I", "toString", "()Ljava/lang/String;", "forObsoleteRfc2965", "g", "(Z)Ljava/lang/String;", "a", "Ljava/lang/String;", "e", "b", "h", "c", "J", "()J", "d", "f", "Z", "()Z", "i", "j", "k", "okhttp"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C8411n {

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: l */
    public static final Pattern f32144l = Pattern.compile("(\\d{2,4})[^\\d]*");

    /* JADX INFO: renamed from: m */
    public static final Pattern f32145m = Pattern.compile("(?i)(jan|feb|mar|apr|may|jun|jul|aug|sep|oct|nov|dec).*");

    /* JADX INFO: renamed from: n */
    public static final Pattern f32146n = Pattern.compile("(\\d{1,2})[^\\d]*");

    /* JADX INFO: renamed from: o */
    public static final Pattern f32147o = Pattern.compile("(\\d{1,2}):(\\d{1,2}):(\\d{1,2})[^\\d]*");

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final String name;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final String value;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final long expiresAt;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final String domain;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final String path;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public final boolean secure;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public final boolean httpOnly;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    public final boolean persistent;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public final boolean hostOnly;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    @Nullable
    public final String sameSite;

    /* JADX INFO: renamed from: mv.n$a, reason: from kotlin metadata */
    @Metadata(m29991d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J!\u0010\t\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\t\u0010\nJ)\u0010\r\u001a\u0004\u0018\u00010\b2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0000¢\u0006\u0004\b\r\u0010\u000eJ%\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\b0\u00112\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u000fH\u0007¢\u0006\u0004\b\u0012\u0010\u0013J\u001f\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0014\u001a\u00020\u00062\u0006\u0010\u0015\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J'\u0010\u001d\u001a\u00020\u000b2\u0006\u0010\u0019\u001a\u00020\u00062\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u001c\u001a\u00020\u001aH\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ/\u0010!\u001a\u00020\u001a2\u0006\u0010\u001f\u001a\u00020\u00062\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u001c\u001a\u00020\u001a2\u0006\u0010 \u001a\u00020\u0016H\u0002¢\u0006\u0004\b!\u0010\"J\u0017\u0010#\u001a\u00020\u000b2\u0006\u0010\u0019\u001a\u00020\u0006H\u0002¢\u0006\u0004\b#\u0010$J\u0017\u0010%\u001a\u00020\u00062\u0006\u0010\u0019\u001a\u00020\u0006H\u0002¢\u0006\u0004\b%\u0010&R\u001c\u0010)\u001a\n (*\u0004\u0018\u00010'0'8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010*R\u001c\u0010+\u001a\n (*\u0004\u0018\u00010'0'8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010*R\u001c\u0010,\u001a\n (*\u0004\u0018\u00010'0'8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u0010*R\u001c\u0010-\u001a\n (*\u0004\u0018\u00010'0'8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u0010*¨\u0006."}, m29992d2 = {"Lmv/n$a;", BuildConfig.FLAVOR, "<init>", "()V", "Lmv/z;", "url", BuildConfig.FLAVOR, "setCookie", "Lmv/n;", "c", "(Lmv/z;Ljava/lang/String;)Lmv/n;", BuildConfig.FLAVOR, "currentTimeMillis", "d", "(JLmv/z;Ljava/lang/String;)Lmv/n;", "Lmv/y;", "headers", BuildConfig.FLAVOR, "e", "(Lmv/z;Lmv/y;)Ljava/util/List;", "urlHost", "domain", BuildConfig.FLAVOR, "b", "(Ljava/lang/String;Ljava/lang/String;)Z", "s", BuildConfig.FLAVOR, "pos", "limit", "g", "(Ljava/lang/String;II)J", "input", "invert", "a", "(Ljava/lang/String;IIZ)I", "h", "(Ljava/lang/String;)J", "f", "(Ljava/lang/String;)Ljava/lang/String;", "Ljava/util/regex/Pattern;", "kotlin.jvm.PlatformType", "YEAR_PATTERN", "Ljava/util/regex/Pattern;", "MONTH_PATTERN", "DAY_OF_MONTH_PATTERN", "TIME_PATTERN", "okhttp"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final int m34533a(String input, int pos, int limit, boolean invert) {
            while (pos < limit) {
                char cCharAt = input.charAt(pos);
                if (((cCharAt < ' ' && cCharAt != '\t') || cCharAt >= 127 || ('0' <= cCharAt && cCharAt < ':') || (('a' <= cCharAt && cCharAt < '{') || (('A' <= cCharAt && cCharAt < '[') || cCharAt == ':'))) == (!invert)) {
                    return pos;
                }
                pos++;
            }
            return limit;
        }

        /* JADX INFO: renamed from: b */
        public final boolean m34534b(String urlHost, String domain) {
            if (Intrinsics.m30301c(urlHost, domain)) {
                return true;
            }
            return C7318x.m30621D(urlHost, domain, false, 2, null) && urlHost.charAt((urlHost.length() - domain.length()) - 1) == '.' && !C9054l.m36973a(urlHost);
        }

        @Nullable
        /* JADX INFO: renamed from: c */
        public final C8411n m34535c(@NotNull C8423z url, @NotNull String setCookie) {
            Intrinsics.checkNotNullParameter(url, "url");
            Intrinsics.checkNotNullParameter(setCookie, "setCookie");
            return m34536d(System.currentTimeMillis(), url, setCookie);
        }

        @Nullable
        /* JADX INFO: renamed from: d */
        public final C8411n m34536d(long currentTimeMillis, @NotNull C8423z url, @NotNull String setCookie) {
            long j10;
            Intrinsics.checkNotNullParameter(url, "url");
            Intrinsics.checkNotNullParameter(setCookie, "setCookie");
            int iM37004l = C9056n.m37004l(setCookie, ';', 0, 0, 6, null);
            int iM37004l2 = C9056n.m37004l(setCookie, '=', 0, iM37004l, 2, null);
            C8411n c8411n = null;
            if (iM37004l2 == iM37004l) {
                return null;
            }
            String strM36990F = C9056n.m36990F(setCookie, 0, iM37004l2, 1, null);
            if (strM36990F.length() == 0 || C9056n.m37008p(strM36990F) != -1) {
                return null;
            }
            String strM36989E = C9056n.m36989E(setCookie, iM37004l2 + 1, iM37004l);
            if (C9056n.m37008p(strM36989E) != -1) {
                return null;
            }
            int i10 = iM37004l + 1;
            int length = setCookie.length();
            String strM34538f = null;
            String str = null;
            String str2 = null;
            boolean z10 = false;
            boolean z11 = false;
            boolean z12 = false;
            boolean z13 = true;
            long jM34540h = -1;
            long jM34539g = 253402300799999L;
            while (i10 < length) {
                int iM37002j = C9056n.m37002j(setCookie, ';', i10, length);
                int iM37002j2 = C9056n.m37002j(setCookie, '=', i10, iM37002j);
                String strM36989E2 = C9056n.m36989E(setCookie, i10, iM37002j2);
                String strM36989E3 = iM37002j2 < iM37002j ? C9056n.m36989E(setCookie, iM37002j2 + 1, iM37002j) : BuildConfig.FLAVOR;
                C8411n c8411n2 = c8411n;
                if (C7318x.m30622E(strM36989E2, "expires", true)) {
                    try {
                        jM34539g = m34539g(strM36989E3, 0, strM36989E3.length());
                        z11 = true;
                    } catch (NumberFormatException | IllegalArgumentException unused) {
                    }
                } else if (C7318x.m30622E(strM36989E2, "max-age", true)) {
                    jM34540h = m34540h(strM36989E3);
                    z11 = true;
                } else if (C7318x.m30622E(strM36989E2, "domain", true)) {
                    strM34538f = m34538f(strM36989E3);
                    z13 = false;
                } else if (C7318x.m30622E(strM36989E2, "path", true)) {
                    str = strM36989E3;
                } else if (C7318x.m30622E(strM36989E2, "secure", true)) {
                    z12 = true;
                } else if (C7318x.m30622E(strM36989E2, "httponly", true)) {
                    z10 = true;
                } else if (C7318x.m30622E(strM36989E2, "samesite", true)) {
                    str2 = strM36989E3;
                }
                i10 = iM37002j + 1;
                c8411n = c8411n2;
            }
            C8411n c8411n3 = c8411n;
            if (jM34540h == Long.MIN_VALUE) {
                j10 = Long.MIN_VALUE;
            } else if (jM34540h != -1) {
                long j11 = currentTimeMillis + (jM34540h <= 9223372036854775L ? jM34540h * ((long) 1000) : Long.MAX_VALUE);
                j10 = (j11 < currentTimeMillis || j11 > 253402300799999L) ? 253402300799999L : j11;
            } else {
                j10 = jM34539g;
            }
            String host = url.getHost();
            if (strM34538f == null) {
                strM34538f = host;
            } else if (!m34534b(host, strM34538f)) {
                return c8411n3;
            }
            if (host.length() != strM34538f.length() && C1066c.INSTANCE.m5987c().m5983c(strM34538f) == null) {
                return c8411n3;
            }
            String strSubstring = "/";
            if (str == null || !C7318x.m30637T(str, "/", false, 2, c8411n3)) {
                String strM34593c = url.m34593c();
                int iS0 = StringsKt.m30517s0(strM34593c, '/', 0, false, 6, null);
                if (iS0 != 0) {
                    strSubstring = strM34593c.substring(0, iS0);
                    Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                }
                str = strSubstring;
            }
            return new C8411n(strM36990F, strM36989E, j10, strM34538f, str, z12, z10, z11, z13, str2, null);
        }

        @NotNull
        /* JADX INFO: renamed from: e */
        public final List<C8411n> m34537e(@NotNull C8423z url, @NotNull C8422y headers) {
            Intrinsics.checkNotNullParameter(url, "url");
            Intrinsics.checkNotNullParameter(headers, "headers");
            List<String> listM34578h = headers.m34578h("Set-Cookie");
            int size = listM34578h.size();
            List<C8411n> listUnmodifiableList = null;
            ArrayList arrayList = null;
            for (int i10 = 0; i10 < size; i10++) {
                C8411n c8411nM34535c = m34535c(url, listM34578h.get(i10));
                if (c8411nM34535c != null) {
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                    }
                    arrayList.add(c8411nM34535c);
                }
            }
            if (arrayList != null) {
                listUnmodifiableList = Collections.unmodifiableList(arrayList);
                Intrinsics.checkNotNullExpressionValue(listUnmodifiableList, "unmodifiableList(...)");
            }
            return listUnmodifiableList == null ? C7220p.m30215k() : listUnmodifiableList;
        }

        /* JADX INFO: renamed from: f */
        public final String m34538f(String s8) {
            if (C7318x.m30621D(s8, ".", false, 2, null)) {
                throw new IllegalArgumentException("Failed requirement.");
            }
            String strM36983k = C9054l.m36983k(StringsKt.m30456G0(s8, "."));
            if (strM36983k != null) {
                return strM36983k;
            }
            throw new IllegalArgumentException();
        }

        /* JADX INFO: renamed from: g */
        public final long m34539g(String s8, int pos, int limit) {
            int iM34533a = m34533a(s8, pos, limit, false);
            Matcher matcher = C8411n.f32147o.matcher(s8);
            int i10 = -1;
            int i11 = -1;
            int i12 = -1;
            int iN0 = -1;
            int i13 = -1;
            int i14 = -1;
            while (iM34533a < limit) {
                int iM34533a2 = m34533a(s8, iM34533a + 1, limit, true);
                matcher.region(iM34533a, iM34533a2);
                if (i11 == -1 && matcher.usePattern(C8411n.f32147o).matches()) {
                    String strGroup = matcher.group(1);
                    Intrinsics.checkNotNullExpressionValue(strGroup, "group(...)");
                    i11 = Integer.parseInt(strGroup);
                    String strGroup2 = matcher.group(2);
                    Intrinsics.checkNotNullExpressionValue(strGroup2, "group(...)");
                    i13 = Integer.parseInt(strGroup2);
                    String strGroup3 = matcher.group(3);
                    Intrinsics.checkNotNullExpressionValue(strGroup3, "group(...)");
                    i14 = Integer.parseInt(strGroup3);
                } else if (i12 == -1 && matcher.usePattern(C8411n.f32146n).matches()) {
                    String strGroup4 = matcher.group(1);
                    Intrinsics.checkNotNullExpressionValue(strGroup4, "group(...)");
                    i12 = Integer.parseInt(strGroup4);
                } else if (iN0 == -1 && matcher.usePattern(C8411n.f32145m).matches()) {
                    String strGroup5 = matcher.group(1);
                    Intrinsics.checkNotNullExpressionValue(strGroup5, "group(...)");
                    Locale US = Locale.US;
                    Intrinsics.checkNotNullExpressionValue(US, "US");
                    String lowerCase = strGroup5.toLowerCase(US);
                    Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                    String strPattern = C8411n.f32145m.pattern();
                    Intrinsics.checkNotNullExpressionValue(strPattern, "pattern(...)");
                    iN0 = StringsKt.m30508n0(strPattern, lowerCase, 0, false, 6, null) / 4;
                } else if (i10 == -1 && matcher.usePattern(C8411n.f32144l).matches()) {
                    String strGroup6 = matcher.group(1);
                    Intrinsics.checkNotNullExpressionValue(strGroup6, "group(...)");
                    i10 = Integer.parseInt(strGroup6);
                }
                iM34533a = m34533a(s8, iM34533a2 + 1, limit, false);
            }
            if (70 <= i10 && i10 < 100) {
                i10 += 1900;
            }
            if (i10 >= 0 && i10 < 70) {
                i10 += 2000;
            }
            if (i10 < 1601) {
                throw new IllegalArgumentException("Failed requirement.");
            }
            if (iN0 == -1) {
                throw new IllegalArgumentException("Failed requirement.");
            }
            if (1 > i12 || i12 >= 32) {
                throw new IllegalArgumentException("Failed requirement.");
            }
            if (i11 < 0 || i11 >= 24) {
                throw new IllegalArgumentException("Failed requirement.");
            }
            if (i13 < 0 || i13 >= 60) {
                throw new IllegalArgumentException("Failed requirement.");
            }
            if (i14 < 0 || i14 >= 60) {
                throw new IllegalArgumentException("Failed requirement.");
            }
            GregorianCalendar gregorianCalendar = new GregorianCalendar(C9059q.f34474a);
            gregorianCalendar.setLenient(false);
            gregorianCalendar.set(1, i10);
            gregorianCalendar.set(2, iN0 - 1);
            gregorianCalendar.set(5, i12);
            gregorianCalendar.set(11, i11);
            gregorianCalendar.set(12, i13);
            gregorianCalendar.set(13, i14);
            gregorianCalendar.set(14, 0);
            return gregorianCalendar.getTimeInMillis();
        }

        /* JADX INFO: renamed from: h */
        public final long m34540h(String s8) {
            try {
                long j10 = Long.parseLong(s8);
                if (j10 <= 0) {
                    return Long.MIN_VALUE;
                }
                return j10;
            } catch (NumberFormatException e10) {
                if (new Regex("-?\\d+").m30443f(s8)) {
                    return C7318x.m30637T(s8, "-", false, 2, null) ? Long.MIN_VALUE : Long.MAX_VALUE;
                }
                throw e10;
            }
        }

        public Companion() {
        }
    }

    public /* synthetic */ C8411n(String str, String str2, long j10, String str3, String str4, boolean z10, boolean z11, boolean z12, boolean z13, String str5, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, j10, str3, str4, z10, z11, z12, z13, str5);
    }

    @Nullable
    /* JADX INFO: renamed from: f */
    public static final C8411n m34529f(@NotNull C8423z c8423z, @NotNull String str) {
        return INSTANCE.m34535c(c8423z, str);
    }

    @NotNull
    /* JADX INFO: renamed from: e, reason: from getter */
    public final String getName() {
        return this.name;
    }

    public boolean equals(@Nullable Object other) {
        if (!(other instanceof C8411n)) {
            return false;
        }
        C8411n c8411n = (C8411n) other;
        return Intrinsics.m30301c(c8411n.name, this.name) && Intrinsics.m30301c(c8411n.value, this.value) && c8411n.expiresAt == this.expiresAt && Intrinsics.m30301c(c8411n.domain, this.domain) && Intrinsics.m30301c(c8411n.path, this.path) && c8411n.secure == this.secure && c8411n.httpOnly == this.httpOnly && c8411n.persistent == this.persistent && c8411n.hostOnly == this.hostOnly && Intrinsics.m30301c(c8411n.sameSite, this.sameSite);
    }

    @NotNull
    /* JADX INFO: renamed from: g */
    public final String m34531g(boolean forObsoleteRfc2965) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(this.name);
        sb2.append('=');
        sb2.append(this.value);
        if (this.persistent) {
            if (this.expiresAt == Long.MIN_VALUE) {
                sb2.append("; max-age=0");
            } else {
                sb2.append("; expires=");
                sb2.append(C11122c.m43767b(new Date(this.expiresAt)));
            }
        }
        if (!this.hostOnly) {
            sb2.append("; domain=");
            if (forObsoleteRfc2965) {
                sb2.append(".");
            }
            sb2.append(this.domain);
        }
        sb2.append("; path=");
        sb2.append(this.path);
        if (this.secure) {
            sb2.append("; secure");
        }
        if (this.httpOnly) {
            sb2.append("; httponly");
        }
        if (this.sameSite != null) {
            sb2.append("; samesite=");
            sb2.append(this.sameSite);
        }
        String string = sb2.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    @NotNull
    /* JADX INFO: renamed from: h, reason: from getter */
    public final String getValue() {
        return this.value;
    }

    @IgnoreJRERequirement
    public int hashCode() {
        int iHashCode = (((((((((((((((((527 + this.name.hashCode()) * 31) + this.value.hashCode()) * 31) + Long.hashCode(this.expiresAt)) * 31) + this.domain.hashCode()) * 31) + this.path.hashCode()) * 31) + Boolean.hashCode(this.secure)) * 31) + Boolean.hashCode(this.httpOnly)) * 31) + Boolean.hashCode(this.persistent)) * 31) + Boolean.hashCode(this.hostOnly)) * 31;
        String str = this.sameSite;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return m34531g(false);
    }

    public C8411n(String str, String str2, long j10, String str3, String str4, boolean z10, boolean z11, boolean z12, boolean z13, String str5) {
        this.name = str;
        this.value = str2;
        this.expiresAt = j10;
        this.domain = str3;
        this.path = str4;
        this.secure = z10;
        this.httpOnly = z11;
        this.persistent = z12;
        this.hostOnly = z13;
        this.sameSite = str5;
    }
}
