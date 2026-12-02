package p121f4;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MenuItem;
import android.view.View;
import androidx.annotation.NonNull;
import p549x2.C12778g;

/* JADX INFO: renamed from: f4.y */
/* JADX INFO: loaded from: classes.dex */
public class C4935y {

    /* JADX INFO: renamed from: a */
    public final AbstractC4883a0<?> f20098a;

    public C4935y(AbstractC4883a0<?> abstractC4883a0) {
        this.f20098a = abstractC4883a0;
    }

    @NonNull
    /* JADX INFO: renamed from: b */
    public static C4935y m23672b(@NonNull AbstractC4883a0<?> abstractC4883a0) {
        return new C4935y((AbstractC4883a0) C12778g.m48588h(abstractC4883a0, "callbacks == null"));
    }

    /* JADX INFO: renamed from: a */
    public void m23673a(ComponentCallbacksC4919q componentCallbacksC4919q) {
        AbstractC4908k0 fragmentManager = this.f20098a.getFragmentManager();
        AbstractC4883a0<?> abstractC4883a0 = this.f20098a;
        fragmentManager.m23344p(abstractC4883a0, abstractC4883a0, componentCallbacksC4919q);
    }

    /* JADX INFO: renamed from: c */
    public void m23674c() {
        this.f20098a.getFragmentManager().m23265C();
    }

    /* JADX INFO: renamed from: d */
    public boolean m23675d(@NonNull MenuItem menuItem) {
        return this.f20098a.getFragmentManager().m23271F(menuItem);
    }

    /* JADX INFO: renamed from: e */
    public void m23676e() {
        this.f20098a.getFragmentManager().m23273G();
    }

    /* JADX INFO: renamed from: f */
    public void m23677f() {
        this.f20098a.getFragmentManager().m23276I();
    }

    /* JADX INFO: renamed from: g */
    public void m23678g() {
        this.f20098a.getFragmentManager().m23293R();
    }

    /* JADX INFO: renamed from: h */
    public void m23679h() {
        this.f20098a.getFragmentManager().m23301V();
    }

    /* JADX INFO: renamed from: i */
    public void m23680i() {
        this.f20098a.getFragmentManager().m23303W();
    }

    /* JADX INFO: renamed from: j */
    public void m23681j() {
        this.f20098a.getFragmentManager().m23307Y();
    }

    /* JADX INFO: renamed from: k */
    public boolean m23682k() {
        return this.f20098a.getFragmentManager().m23321f0(true);
    }

    @NonNull
    /* JADX INFO: renamed from: l */
    public AbstractC4908k0 m23683l() {
        return this.f20098a.getFragmentManager();
    }

    /* JADX INFO: renamed from: m */
    public void m23684m() {
        this.f20098a.getFragmentManager().m23306X0();
    }

    /* JADX INFO: renamed from: n */
    public View m23685n(View view, @NonNull String str, @NonNull Context context, @NonNull AttributeSet attributeSet) {
        return this.f20098a.getFragmentManager().m23264B0().onCreateView(view, str, context, attributeSet);
    }
}
