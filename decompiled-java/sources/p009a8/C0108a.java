package p009a8;

import androidx.annotation.NonNull;
import com.github.luben.zstd.BuildConfig;
import java.nio.charset.Charset;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;
import java.util.regex.Pattern;
import p044c8.InterfaceC1501g;
import p615z7.C13745c;

/* JADX INFO: renamed from: a8.a */
/* JADX INFO: loaded from: classes.dex */
public final class C0108a implements InterfaceC1501g {

    /* JADX INFO: renamed from: c */
    public static final String f376c;

    /* JADX INFO: renamed from: d */
    public static final String f377d;

    /* JADX INFO: renamed from: e */
    public static final String f378e;

    /* JADX INFO: renamed from: f */
    public static final Set<C13745c> f379f;

    /* JADX INFO: renamed from: g */
    public static final C0108a f380g;

    /* JADX INFO: renamed from: h */
    public static final C0108a f381h;

    /* JADX INFO: renamed from: a */
    @NonNull
    public final String f382a;

    /* JADX INFO: renamed from: b */
    public final String f383b;

    static {
        String strM334a = C0112e.m334a("hts/frbslgiggolai.o/0clgbthfra=snpoo", "tp:/ieaeogn.ogepscmvc/o/ac?omtjo_rt3");
        f376c = strM334a;
        String strM334a2 = C0112e.m334a("hts/frbslgigp.ogepscmv/ieo/eaybtho", "tp:/ieaeogn-agolai.o/1frlglgc/aclg");
        f377d = strM334a2;
        String strM334a3 = C0112e.m334a("AzSCki82AwsLzKd5O8zo", "IayckHiZRO1EFl1aGoK");
        f378e = strM334a3;
        f379f = Collections.unmodifiableSet(new HashSet(Arrays.asList(C13745c.m52282b("proto"), C13745c.m52282b("json"))));
        f380g = new C0108a(strM334a, null);
        f381h = new C0108a(strM334a2, strM334a3);
    }

    public C0108a(@NonNull String str, String str2) {
        this.f382a = str;
        this.f383b = str2;
    }

    @NonNull
    /* JADX INFO: renamed from: c */
    public static C0108a m314c(@NonNull byte[] bArr) {
        String str = new String(bArr, Charset.forName("UTF-8"));
        if (!str.startsWith("1$")) {
            throw new IllegalArgumentException("Version marker missing from extras");
        }
        String[] strArrSplit = str.substring(2).split(Pattern.quote("\\"), 2);
        if (strArrSplit.length != 2) {
            throw new IllegalArgumentException("Extra is not a valid encoded LegacyFlgDestination");
        }
        String str2 = strArrSplit[0];
        if (str2.isEmpty()) {
            throw new IllegalArgumentException("Missing endpoint in CCTDestination extras");
        }
        String str3 = strArrSplit[1];
        if (str3.isEmpty()) {
            str3 = null;
        }
        return new C0108a(str2, str3);
    }

    @Override // p044c8.InterfaceC1501g
    /* JADX INFO: renamed from: a */
    public Set<C13745c> mo315a() {
        return f379f;
    }

    /* JADX INFO: renamed from: b */
    public byte[] m316b() {
        String str = this.f383b;
        if (str == null && this.f382a == null) {
            return null;
        }
        String str2 = this.f382a;
        if (str == null) {
            str = BuildConfig.FLAVOR;
        }
        return String.format("%s%s%s%s", "1$", str2, "\\", str).getBytes(Charset.forName("UTF-8"));
    }

    /* JADX INFO: renamed from: d */
    public String m317d() {
        return this.f383b;
    }

    @NonNull
    /* JADX INFO: renamed from: e */
    public String m318e() {
        return this.f382a;
    }

    @Override // p044c8.InterfaceC1500f
    public byte[] getExtras() {
        return m316b();
    }

    @Override // p044c8.InterfaceC1500f
    @NonNull
    public String getName() {
        return "cct";
    }
}
