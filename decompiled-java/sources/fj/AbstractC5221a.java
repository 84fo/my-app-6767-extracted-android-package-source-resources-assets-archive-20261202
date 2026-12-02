package fj;

import android.R;
import android.view.View;
import com.roblox.client.AbstractActivityC2931a;
import p121f4.ActivityC4929v;
import p506vk.C12120b;

/* JADX INFO: renamed from: fj.a */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC5221a {

    /* JADX INFO: renamed from: a */
    public ActivityC4929v f20721a;

    public AbstractC5221a(ActivityC4929v activityC4929v) {
        this.f20721a = activityC4929v;
    }

    /* JADX INFO: renamed from: a */
    public boolean m24240a() {
        ActivityC4929v activityC4929v = this.f20721a;
        if (activityC4929v == null) {
            return false;
        }
        return ((activityC4929v instanceof AbstractActivityC2931a) && ((AbstractActivityC2931a) activityC4929v).m15188N1()) ? false : true;
    }

    /* JADX INFO: renamed from: b */
    public int m24241b() {
        View viewFindViewById = this.f20721a.findViewById(R.id.content);
        C12120b c12120bM46733b = C12120b.m46733b(viewFindViewById.getRootView(), this.f20721a.getWindowManager(), viewFindViewById, ((AbstractActivityC2931a) this.f20721a).m15324G1().m45349d());
        return (c12120bM46733b.f44219b - c12120bM46733b.f44224g) - c12120bM46733b.f44220c;
    }
}
