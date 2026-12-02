package aw;

import com.github.luben.zstd.BuildConfig;
import java.net.IDN;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p115ew.C4728h;
import p317nv.C9056n;
import p605yu.C13422p;
import p638kotlin.Metadata;
import p638kotlin.collections.C7218o;
import p638kotlin.collections.C7220p;
import p638kotlin.collections.CollectionsKt;
import p638kotlin.jvm.internal.DefaultConstructorMarker;
import p638kotlin.jvm.internal.Intrinsics;
import p638kotlin.text.Charsets;
import p638kotlin.text.StringsKt;

/* JADX INFO: renamed from: aw.c */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m29991d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\b\u0018\u0000 \u000e2\u00020\u0001:\u0001\u0010B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\b\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u001d\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00060\n2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u000b\u0010\fJ#\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00060\n2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00060\nH\u0002¢\u0006\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, m29992d2 = {"Law/c;", BuildConfig.FLAVOR, "Law/d;", "publicSuffixList", "<init>", "(Law/d;)V", BuildConfig.FLAVOR, "domain", "c", "(Ljava/lang/String;)Ljava/lang/String;", BuildConfig.FLAVOR, "d", "(Ljava/lang/String;)Ljava/util/List;", "domainLabels", "b", "(Ljava/util/List;)Ljava/util/List;", "a", "Law/d;", "okhttp"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C1066c {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: c */
    @NotNull
    public static final C4728h f4459c = C4728h.INSTANCE.m22479e(42);

    /* JADX INFO: renamed from: d */
    @NotNull
    public static final List<String> f4460d = C7218o.m30201d("*");

    /* JADX INFO: renamed from: e */
    @NotNull
    public static C1066c f4461e = new C1066c(C1068e.m5988a(InterfaceC1067d.INSTANCE));

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC1067d publicSuffixList;

    /* JADX INFO: renamed from: aw.c$a, reason: from kotlin metadata */
    @Metadata(m29991d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\f\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J+\u0010\r\u001a\u0004\u0018\u00010\f*\u00020\u00072\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00070\b2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u000f\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\f0\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0015\u001a\u00020\u00148\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0016\u0010\u0017\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018¨\u0006\u0019"}, m29992d2 = {"Law/c$a;", BuildConfig.FLAVOR, "<init>", "()V", "Law/c;", "c", "()Law/c;", "Lew/h;", BuildConfig.FLAVOR, "labels", BuildConfig.FLAVOR, "labelIndex", BuildConfig.FLAVOR, "b", "(Lew/h;[Lew/h;I)Ljava/lang/String;", "WILDCARD_LABEL", "Lew/h;", BuildConfig.FLAVOR, "PREVAILING_RULE", "Ljava/util/List;", BuildConfig.FLAVOR, "EXCEPTION_MARKER", "C", "instance", "Law/c;", "okhttp"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: b */
        public final String m5986b(C4728h c4728h, C4728h[] c4728hArr, int i10) {
            int i11;
            int iM36994b;
            boolean z10;
            int iM36994b2;
            int iM22450I = c4728h.m22450I();
            int i12 = 0;
            while (i12 < iM22450I) {
                int i13 = (i12 + iM22450I) / 2;
                while (i13 > -1 && c4728h.m22462k(i13) != 10) {
                    i13--;
                }
                int i14 = i13 + 1;
                int i15 = 1;
                while (true) {
                    i11 = i14 + i15;
                    if (c4728h.m22462k(i11) == 10) {
                        break;
                    }
                    i15++;
                }
                int i16 = i11 - i14;
                int i17 = i10;
                boolean z11 = false;
                int i18 = 0;
                int i19 = 0;
                while (true) {
                    if (z11) {
                        iM36994b = 46;
                        z10 = false;
                    } else {
                        boolean z12 = z11;
                        iM36994b = C9056n.m36994b(c4728hArr[i17].m22462k(i18), 255);
                        z10 = z12;
                    }
                    iM36994b2 = iM36994b - C9056n.m36994b(c4728h.m22462k(i14 + i19), 255);
                    if (iM36994b2 != 0) {
                        break;
                    }
                    i19++;
                    i18++;
                    if (i19 == i16) {
                        break;
                    }
                    if (c4728hArr[i17].m22450I() != i18) {
                        z11 = z10;
                    } else {
                        if (i17 == c4728hArr.length - 1) {
                            break;
                        }
                        i17++;
                        z11 = true;
                        i18 = -1;
                    }
                }
                if (iM36994b2 >= 0) {
                    if (iM36994b2 <= 0) {
                        int i20 = i16 - i19;
                        int iM22450I2 = c4728hArr[i17].m22450I() - i18;
                        int length = c4728hArr.length;
                        for (int i21 = i17 + 1; i21 < length; i21++) {
                            iM22450I2 += c4728hArr[i21].m22450I();
                        }
                        if (iM22450I2 >= i20) {
                            if (iM22450I2 <= i20) {
                                return c4728h.mo22453L(i14, i16 + i14).mo22452K(Charsets.UTF_8);
                            }
                        }
                    }
                    i12 = i11 + 1;
                }
                iM22450I = i13;
            }
            return null;
        }

        @NotNull
        /* JADX INFO: renamed from: c */
        public final C1066c m5987c() {
            return C1066c.f4461e;
        }

        public Companion() {
        }
    }

    public C1066c(@NotNull InterfaceC1067d publicSuffixList) {
        Intrinsics.checkNotNullParameter(publicSuffixList, "publicSuffixList");
        this.publicSuffixList = publicSuffixList;
    }

    /* JADX INFO: renamed from: b */
    public final List<String> m5982b(List<String> domainLabels) {
        String str;
        String strM5986b;
        String str2;
        List<String> listM30215k;
        List<String> listM30215k2;
        this.publicSuffixList.mo5975b();
        int size = domainLabels.size();
        C4728h[] c4728hArr = new C4728h[size];
        for (int i10 = 0; i10 < size; i10++) {
            c4728hArr[i10] = C4728h.INSTANCE.m22478d(domainLabels.get(i10));
        }
        int i11 = 0;
        while (true) {
            str = null;
            if (i11 >= size) {
                strM5986b = null;
                break;
            }
            strM5986b = INSTANCE.m5986b(this.publicSuffixList.mo5974a(), c4728hArr, i11);
            if (strM5986b != null) {
                break;
            }
            i11++;
        }
        if (size <= 1) {
            str2 = null;
            break;
        }
        C4728h[] c4728hArr2 = (C4728h[]) c4728hArr.clone();
        int length = c4728hArr2.length - 1;
        int i12 = 0;
        while (true) {
            if (i12 >= length) {
                str2 = null;
                break;
            }
            c4728hArr2[i12] = f4459c;
            String strM5986b2 = INSTANCE.m5986b(this.publicSuffixList.mo5974a(), c4728hArr2, i12);
            if (strM5986b2 != null) {
                str2 = strM5986b2;
                break;
            }
            i12++;
        }
        if (str2 != null) {
            int i13 = size - 1;
            for (int i14 = 0; i14 < i13; i14++) {
                String strM5986b3 = INSTANCE.m5986b(this.publicSuffixList.mo5976c(), c4728hArr, i14);
                if (strM5986b3 != null) {
                    str = strM5986b3;
                    break;
                }
            }
        }
        if (str != null) {
            return StringsKt.m30463N0('!' + str, new char[]{'.'}, false, 0, 6, null);
        }
        if (strM5986b == null && str2 == null) {
            return f4460d;
        }
        if (strM5986b == null || (listM30215k = StringsKt.m30463N0(strM5986b, new char[]{'.'}, false, 0, 6, null)) == null) {
            listM30215k = C7220p.m30215k();
        }
        if (str2 == null || (listM30215k2 = StringsKt.m30463N0(str2, new char[]{'.'}, false, 0, 6, null)) == null) {
            listM30215k2 = C7220p.m30215k();
        }
        return listM30215k.size() > listM30215k2.size() ? listM30215k : listM30215k2;
    }

    @Nullable
    /* JADX INFO: renamed from: c */
    public final String m5983c(@NotNull String domain) {
        int size;
        int size2;
        Intrinsics.checkNotNullParameter(domain, "domain");
        String unicode = IDN.toUnicode(domain);
        Intrinsics.checkNotNull(unicode);
        List<String> listM5984d = m5984d(unicode);
        List<String> listM5982b = m5982b(listM5984d);
        if (listM5984d.size() == listM5982b.size() && listM5982b.get(0).charAt(0) != '!') {
            return null;
        }
        if (listM5982b.get(0).charAt(0) == '!') {
            size = listM5984d.size();
            size2 = listM5982b.size();
        } else {
            size = listM5984d.size();
            size2 = listM5982b.size() + 1;
        }
        return C13422p.m51129w(C13422p.m51121o(CollectionsKt.m30023U(m5984d(domain)), size - size2), ".", null, null, 0, null, null, 62, null);
    }

    /* JADX INFO: renamed from: d */
    public final List<String> m5984d(String domain) {
        List<String> listN0 = StringsKt.m30463N0(domain, new char[]{'.'}, false, 0, 6, null);
        return Intrinsics.m30301c(CollectionsKt.m30044o0(listN0), BuildConfig.FLAVOR) ? CollectionsKt.m30029Z(listN0, 1) : listN0;
    }
}
