package p331ob;

import java.util.Calendar;
import java.util.Locale;
import java.util.concurrent.TimeUnit;

/* JADX INFO: renamed from: ob.c0 */
/* JADX INFO: loaded from: classes.dex */
public final class C9238c0 extends AbstractC9466p8 {

    /* JADX INFO: renamed from: c */
    public long f35064c;

    /* JADX INFO: renamed from: d */
    public String f35065d;

    public C9238c0(C9397l7 c9397l7) {
        super(c9397l7);
    }

    @Override // p331ob.AbstractC9466p8
    /* JADX INFO: renamed from: i */
    public final boolean mo37564i() {
        Calendar calendar = Calendar.getInstance();
        this.f35064c = TimeUnit.MINUTES.convert(calendar.get(15) + calendar.get(16), TimeUnit.MILLISECONDS);
        Locale locale = Locale.getDefault();
        String language = locale.getLanguage();
        Locale locale2 = Locale.ENGLISH;
        String lowerCase = language.toLowerCase(locale2);
        String lowerCase2 = locale.getCountry().toLowerCase(locale2);
        StringBuilder sb2 = new StringBuilder(String.valueOf(lowerCase).length() + 1 + String.valueOf(lowerCase2).length());
        sb2.append(lowerCase);
        sb2.append("-");
        sb2.append(lowerCase2);
        this.f35065d = sb2.toString();
        return false;
    }

    /* JADX INFO: renamed from: o */
    public final long m37640o() {
        m38143l();
        return this.f35064c;
    }

    /* JADX INFO: renamed from: p */
    public final String m37641p() {
        m38143l();
        return this.f35065d;
    }
}
