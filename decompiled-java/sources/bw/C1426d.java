package bw;

import com.appsflyer.sdk_base.referrer.Payload;
import com.github.luben.zstd.BuildConfig;
import java.security.cert.Certificate;
import java.security.cert.CertificateParsingException;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLException;
import javax.net.ssl.SSLSession;
import org.jetbrains.annotations.NotNull;
import p115ew.C4741n0;
import p317nv.C9054l;
import p638kotlin.Metadata;
import p638kotlin.collections.C7220p;
import p638kotlin.collections.CollectionsKt;
import p638kotlin.jvm.internal.Intrinsics;
import p638kotlin.text.C7318x;
import p638kotlin.text.StringsKt;

/* JADX INFO: renamed from: bw.d */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m29991d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\r\n\u0002\u0010\b\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ\u001d\u0010\r\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u001b\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00040\u000f2\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\u0010\u0010\u0011J\u001f\u0010\u0013\u001a\u00020\b2\u0006\u0010\u0012\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0013\u0010\u000eJ\u001f\u0010\u0015\u001a\u00020\b2\u0006\u0010\u0014\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0015\u0010\u000eJ\u0013\u0010\u0016\u001a\u00020\u0004*\u00020\u0004H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u0013\u0010\u0018\u001a\u00020\b*\u00020\u0004H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J#\u0010\u001b\u001a\u00020\b2\b\u0010\u0014\u001a\u0004\u0018\u00010\u00042\b\u0010\u001a\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ%\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00040\u000f2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u001e\u001a\u00020\u001dH\u0002¢\u0006\u0004\b\u001f\u0010 ¨\u0006!"}, m29992d2 = {"Lbw/d;", "Ljavax/net/ssl/HostnameVerifier;", "<init>", "()V", BuildConfig.FLAVOR, "host", "Ljavax/net/ssl/SSLSession;", "session", BuildConfig.FLAVOR, "verify", "(Ljava/lang/String;Ljavax/net/ssl/SSLSession;)Z", "Ljava/security/cert/X509Certificate;", "certificate", "e", "(Ljava/lang/String;Ljava/security/cert/X509Certificate;)Z", BuildConfig.FLAVOR, "a", "(Ljava/security/cert/X509Certificate;)Ljava/util/List;", "ipAddress", "h", "hostname", "g", "b", "(Ljava/lang/String;)Ljava/lang/String;", "d", "(Ljava/lang/String;)Z", "pattern", "f", "(Ljava/lang/String;Ljava/lang/String;)Z", BuildConfig.FLAVOR, Payload.TYPE, "c", "(Ljava/security/cert/X509Certificate;I)Ljava/util/List;", "okhttp"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C1426d implements HostnameVerifier {

    /* JADX INFO: renamed from: a */
    @NotNull
    public static final C1426d f5931a = new C1426d();

    @NotNull
    /* JADX INFO: renamed from: a */
    public final List<String> m7672a(@NotNull X509Certificate certificate) {
        Intrinsics.checkNotNullParameter(certificate, "certificate");
        return CollectionsKt.m30052w0(m7674c(certificate, 7), m7674c(certificate, 2));
    }

    /* JADX INFO: renamed from: b */
    public final String m7673b(String str) {
        if (!m7675d(str)) {
            return str;
        }
        Locale US = Locale.US;
        Intrinsics.checkNotNullExpressionValue(US, "US");
        String lowerCase = str.toLowerCase(US);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        return lowerCase;
    }

    /* JADX INFO: renamed from: c */
    public final List<String> m7674c(X509Certificate certificate, int type) {
        Object obj;
        try {
            Collection<List<?>> subjectAlternativeNames = certificate.getSubjectAlternativeNames();
            if (subjectAlternativeNames == null) {
                return C7220p.m30215k();
            }
            ArrayList arrayList = new ArrayList();
            for (List<?> list : subjectAlternativeNames) {
                if (list != null && list.size() >= 2 && Intrinsics.m30301c(list.get(0), Integer.valueOf(type)) && (obj = list.get(1)) != null) {
                    arrayList.add((String) obj);
                }
            }
            return arrayList;
        } catch (CertificateParsingException unused) {
            return C7220p.m30215k();
        }
    }

    /* JADX INFO: renamed from: d */
    public final boolean m7675d(String str) {
        return str.length() == ((int) C4741n0.m22534b(str, 0, 0, 3, null));
    }

    /* JADX INFO: renamed from: e */
    public final boolean m7676e(@NotNull String host, @NotNull X509Certificate certificate) {
        Intrinsics.checkNotNullParameter(host, "host");
        Intrinsics.checkNotNullParameter(certificate, "certificate");
        return C9054l.m36973a(host) ? m7679h(host, certificate) : m7678g(host, certificate);
    }

    /* JADX INFO: renamed from: f */
    public final boolean m7677f(String hostname, String pattern) {
        if (hostname != null && hostname.length() != 0 && !C7318x.m30637T(hostname, ".", false, 2, null) && !C7318x.m30621D(hostname, "..", false, 2, null) && pattern != null && pattern.length() != 0 && !C7318x.m30637T(pattern, ".", false, 2, null) && !C7318x.m30621D(pattern, "..", false, 2, null)) {
            if (!C7318x.m30621D(hostname, ".", false, 2, null)) {
                hostname = hostname + '.';
            }
            String str = hostname;
            if (!C7318x.m30621D(pattern, ".", false, 2, null)) {
                pattern = pattern + '.';
            }
            String strM7673b = m7673b(pattern);
            if (!StringsKt.m30482a0(strM7673b, "*", false, 2, null)) {
                return Intrinsics.m30301c(str, strM7673b);
            }
            if (!C7318x.m30637T(strM7673b, "*.", false, 2, null) || StringsKt.m30506m0(strM7673b, '*', 1, false, 4, null) != -1 || str.length() < strM7673b.length() || Intrinsics.m30301c("*.", strM7673b)) {
                return false;
            }
            String strSubstring = strM7673b.substring(1);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            if (!C7318x.m30621D(str, strSubstring, false, 2, null)) {
                return false;
            }
            int length = str.length() - strSubstring.length();
            return length <= 0 || StringsKt.m30517s0(str, '.', length + (-1), false, 4, null) == -1;
        }
        return false;
    }

    /* JADX INFO: renamed from: g */
    public final boolean m7678g(String hostname, X509Certificate certificate) {
        String strM7673b = m7673b(hostname);
        List<String> listM7674c = m7674c(certificate, 2);
        if ((listM7674c instanceof Collection) && listM7674c.isEmpty()) {
            return false;
        }
        Iterator<T> it = listM7674c.iterator();
        while (it.hasNext()) {
            if (f5931a.m7677f(strM7673b, (String) it.next())) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: h */
    public final boolean m7679h(String ipAddress, X509Certificate certificate) {
        String strM36983k = C9054l.m36983k(ipAddress);
        List<String> listM7674c = m7674c(certificate, 7);
        if ((listM7674c instanceof Collection) && listM7674c.isEmpty()) {
            return false;
        }
        Iterator<T> it = listM7674c.iterator();
        while (it.hasNext()) {
            if (Intrinsics.m30301c(strM36983k, C9054l.m36983k((String) it.next()))) {
                return true;
            }
        }
        return false;
    }

    @Override // javax.net.ssl.HostnameVerifier
    public boolean verify(@NotNull String host, @NotNull SSLSession session) {
        Intrinsics.checkNotNullParameter(host, "host");
        Intrinsics.checkNotNullParameter(session, "session");
        if (!m7675d(host)) {
            return false;
        }
        try {
            Certificate certificate = session.getPeerCertificates()[0];
            Intrinsics.m30302d(certificate, "null cannot be cast to non-null type java.security.cert.X509Certificate");
            return m7676e(host, (X509Certificate) certificate);
        } catch (SSLException unused) {
            return false;
        }
    }
}
