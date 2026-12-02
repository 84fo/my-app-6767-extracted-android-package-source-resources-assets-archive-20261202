package p388qi;

import al.C0204d;
import android.content.Context;
import android.view.MotionEvent;
import bi.C1336h;
import p104eh.C4271u0;
import p309nh.C8725j;
import p421ri.C10723a;
import p421ri.C10724b;
import p421ri.C10726d;
import p421ri.C10727e;
import p421ri.C10729g;
import p421ri.C10730h;
import p421ri.C10732j;
import p421ri.C10734l;
import p421ri.C10735m;
import p421ri.C10737o;

/* JADX INFO: renamed from: qi.b */
/* JADX INFO: loaded from: classes2.dex */
public class C10278b extends C0204d {

    /* JADX INFO: renamed from: d */
    public C8725j f38863d;

    public C10278b(Context context) {
        super(context);
    }

    @Override // al.C0204d
    /* JADX INFO: renamed from: a */
    public void mo675a() {
        this.f38863d = null;
        super.mo675a();
    }

    @Override // al.C0204d
    /* JADX INFO: renamed from: d */
    public void mo678d(Context context) {
        super.mo678d(context);
        C8725j c8725j = new C8725j();
        this.f38863d = c8725j;
        c8725j.m35754a(C1336h.m7066a().mo7159N0());
    }

    @Override // al.C0204d
    /* JADX INFO: renamed from: g */
    public void mo681g(Context context) {
        m680f(new C10737o());
        if (!C1336h.m7066a().mo7101E5()) {
            m680f(new C10726d());
        }
        if (!C1336h.m7066a().mo7067A()) {
            m680f(new C10723a());
        }
        m680f(new C10727e());
        m680f(new C10724b());
        m680f(new C10735m());
        m680f(new C10734l(context));
        m680f(new C10730h());
        m680f(new C10732j());
        m680f(new C10729g());
    }

    /* JADX INFO: renamed from: h */
    public void mo41181h() {
    }

    /* JADX INFO: renamed from: i */
    public void mo41182i() {
        if (C1336h.m7066a().mo7209U2()) {
            C4271u0.m20973t();
        }
        if (C1336h.m7066a().mo7175P2()) {
            mo675a();
        }
    }

    @Override // android.view.View
    public boolean onFilterTouchEventForSecurity(MotionEvent motionEvent) {
        return this.f38863d.m35755b(motionEvent) && super.onFilterTouchEventForSecurity(motionEvent);
    }
}
