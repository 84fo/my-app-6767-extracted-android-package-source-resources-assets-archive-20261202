package p218jd;

import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.google.android.material.sidesheet.SideSheetBehavior;

/* JADX INFO: renamed from: jd.b */
/* JADX INFO: loaded from: classes2.dex */
public final class C6844b extends AbstractC6846d {

    /* JADX INFO: renamed from: a */
    public final SideSheetBehavior<? extends View> f27023a;

    public C6844b(@NonNull SideSheetBehavior<? extends View> sideSheetBehavior) {
        this.f27023a = sideSheetBehavior;
    }

    @Override // p218jd.AbstractC6846d
    /* JADX INFO: renamed from: a */
    public int mo28800a(@NonNull ViewGroup.MarginLayoutParams marginLayoutParams) {
        return marginLayoutParams.rightMargin;
    }

    @Override // p218jd.AbstractC6846d
    /* JADX INFO: renamed from: b */
    public float mo28801b(int i10) {
        float fMo28804e = mo28804e();
        return (fMo28804e - i10) / (fMo28804e - mo28803d());
    }

    @Override // p218jd.AbstractC6846d
    /* JADX INFO: renamed from: c */
    public int mo28802c(@NonNull ViewGroup.MarginLayoutParams marginLayoutParams) {
        return marginLayoutParams.rightMargin;
    }

    @Override // p218jd.AbstractC6846d
    /* JADX INFO: renamed from: d */
    public int mo28803d() {
        return Math.max(0, (mo28804e() - this.f27023a.m13307d0()) - this.f27023a.m13314k0());
    }

    @Override // p218jd.AbstractC6846d
    /* JADX INFO: renamed from: e */
    public int mo28804e() {
        return this.f27023a.m13317n0();
    }

    @Override // p218jd.AbstractC6846d
    /* JADX INFO: renamed from: f */
    public int mo28805f() {
        return this.f27023a.m13317n0();
    }

    @Override // p218jd.AbstractC6846d
    /* JADX INFO: renamed from: g */
    public int mo28806g() {
        return mo28803d();
    }

    @Override // p218jd.AbstractC6846d
    /* JADX INFO: renamed from: h */
    public <V extends View> int mo28807h(@NonNull V v8) {
        return v8.getLeft() - this.f27023a.m13314k0();
    }

    @Override // p218jd.AbstractC6846d
    /* JADX INFO: renamed from: i */
    public int mo28808i(@NonNull CoordinatorLayout coordinatorLayout) {
        return coordinatorLayout.getRight();
    }

    @Override // p218jd.AbstractC6846d
    /* JADX INFO: renamed from: j */
    public int mo28809j() {
        return 0;
    }

    @Override // p218jd.AbstractC6846d
    /* JADX INFO: renamed from: k */
    public boolean mo28810k(float f10) {
        return f10 < 0.0f;
    }

    @Override // p218jd.AbstractC6846d
    /* JADX INFO: renamed from: l */
    public boolean mo28811l(@NonNull View view) {
        return view.getLeft() > (mo28804e() + mo28803d()) / 2;
    }

    @Override // p218jd.AbstractC6846d
    /* JADX INFO: renamed from: m */
    public boolean mo28812m(float f10, float f11) {
        return C6847e.m28818a(f10, f11) && Math.abs(f10) > ((float) this.f27023a.m13318o0());
    }

    @Override // p218jd.AbstractC6846d
    /* JADX INFO: renamed from: n */
    public boolean mo28813n(@NonNull View view, float f10) {
        return Math.abs(((float) view.getRight()) + (f10 * this.f27023a.m13312i0())) > this.f27023a.m13313j0();
    }

    @Override // p218jd.AbstractC6846d
    /* JADX INFO: renamed from: o */
    public void mo28814o(@NonNull ViewGroup.MarginLayoutParams marginLayoutParams, int i10) {
        marginLayoutParams.rightMargin = i10;
    }

    @Override // p218jd.AbstractC6846d
    /* JADX INFO: renamed from: p */
    public void mo28815p(@NonNull ViewGroup.MarginLayoutParams marginLayoutParams, int i10, int i11) {
        int iM13317n0 = this.f27023a.m13317n0();
        if (i10 <= iM13317n0) {
            marginLayoutParams.rightMargin = iM13317n0 - i10;
        }
    }
}
