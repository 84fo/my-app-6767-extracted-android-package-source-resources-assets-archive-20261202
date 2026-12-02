package p590yd;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.Intent;
import com.google.android.gms.tasks.Task;
import p457tb.C11292k;
import p457tb.C11296m;
import p619zd.C13809i;
import p619zd.C13820t;
import p619zd.C13823w;

/* JADX INFO: renamed from: yd.m */
/* JADX INFO: loaded from: classes2.dex */
@SuppressLint({"RestrictedApi"})
public final class C13197m {

    /* JADX INFO: renamed from: c */
    public static final C13809i f48361c = new C13809i("ReviewService");

    /* JADX INFO: renamed from: a */
    public C13820t f48362a;

    /* JADX INFO: renamed from: b */
    public final String f48363b;

    /* JADX WARN: Type inference failed for: r7v0, types: [yd.i] */
    public C13197m(Context context) {
        this.f48363b = context.getPackageName();
        if (C13823w.m52357a(context)) {
            this.f48362a = new C13820t(context, f48361c, "com.google.android.finsky.inappreviewservice.InAppReviewService", new Intent("com.google.android.finsky.BIND_IN_APP_REVIEW_SERVICE").setPackage("com.android.vending"), new Object() { // from class: yd.i
            }, null);
        }
    }

    /* JADX INFO: renamed from: a */
    public final Task m50395a() {
        String str = this.f48363b;
        C13809i c13809i = f48361c;
        c13809i.m52329c("requestInAppReview (%s)", str);
        if (this.f48362a == null) {
            c13809i.m52327a("Play Store app is either not installed or not the official version", new Object[0]);
            return C11296m.m44271e(new C13185a(-1));
        }
        C11292k c11292k = new C11292k();
        this.f48362a.m52351s(new C13194j(this, c11292k, c11292k), c11292k);
        return c11292k.m44262a();
    }
}
