package p417rd;

import android.os.Bundle;
import androidx.annotation.NonNull;
import java.util.Date;

/* JADX INFO: renamed from: rd.e */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC10666e {

    /* JADX INFO: renamed from: rd.e$a */
    public static abstract class a {
        @NonNull
        /* JADX INFO: renamed from: a */
        public abstract AbstractC10666e mo42076a();

        @NonNull
        /* JADX INFO: renamed from: b */
        public abstract a mo42077b(Integer num);

        @NonNull
        /* JADX INFO: renamed from: c */
        public abstract a mo42078c(Integer num);

        @NonNull
        /* JADX INFO: renamed from: d */
        public abstract a mo42079d(String str);

        @NonNull
        /* JADX INFO: renamed from: e */
        public abstract a mo42080e(Date date);

        @NonNull
        /* JADX INFO: renamed from: f */
        public abstract a mo42081f(Integer num);
    }

    @NonNull
    /* JADX INFO: renamed from: c */
    public static a m42068c() {
        return new C10674m();
    }

    @NonNull
    /* JADX INFO: renamed from: g */
    public static AbstractC10666e m42069g(@NonNull Bundle bundle) {
        if (!bundle.containsKey("user.status")) {
            return m42068c().mo42076a();
        }
        a aVarM42068c = m42068c();
        aVarM42068c.mo42081f(m42070h(bundle, "user.status"));
        aVarM42068c.mo42077b(m42070h(bundle, "age.range.lower"));
        aVarM42068c.mo42078c(m42070h(bundle, "age.range.upper"));
        aVarM42068c.mo42080e(bundle.containsKey("most.recent.approval.date") ? new Date(bundle.getLong("most.recent.approval.date")) : null);
        aVarM42068c.mo42079d(bundle.containsKey("install.id") ? bundle.getString("install.id") : null);
        return aVarM42068c.mo42076a();
    }

    /* JADX INFO: renamed from: h */
    public static Integer m42070h(Bundle bundle, String str) {
        if (bundle.containsKey(str)) {
            return Integer.valueOf(bundle.getInt(str));
        }
        return null;
    }

    /* JADX INFO: renamed from: a */
    public abstract Integer mo42071a();

    /* JADX INFO: renamed from: b */
    public abstract Integer mo42072b();

    /* JADX INFO: renamed from: d */
    public abstract String mo42073d();

    /* JADX INFO: renamed from: e */
    public abstract Date mo42074e();

    /* JADX INFO: renamed from: f */
    public abstract Integer mo42075f();
}
