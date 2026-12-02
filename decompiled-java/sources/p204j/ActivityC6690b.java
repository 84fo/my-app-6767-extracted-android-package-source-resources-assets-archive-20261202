package p204j;

import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import p095e5.C4069f;
import p116f.InterfaceC4757b;
import p121f4.ActivityC4929v;
import p235k2.C6947b;
import p235k2.C6954i;
import p235k2.C6967v;
import p319o.AbstractC9063b;
import p371q.C10169g1;
import p467u2.C11587j;

/* JADX INFO: renamed from: j.b */
/* JADX INFO: loaded from: classes.dex */
public class ActivityC6690b extends ActivityC4929v implements InterfaceC6691c, C6967v.a {

    /* JADX INFO: renamed from: C */
    public AbstractC6693e f25687C;

    /* JADX INFO: renamed from: D */
    public Resources f25688D;

    /* JADX INFO: renamed from: j.b$a */
    public class a implements C4069f.b {
        public a() {
        }

        @Override // p095e5.C4069f.b
        @NonNull
        /* JADX INFO: renamed from: a */
        public Bundle mo3717a() {
            Bundle bundle = new Bundle();
            ActivityC6690b.this.m28304s1().mo28327A(bundle);
            return bundle;
        }
    }

    /* JADX INFO: renamed from: j.b$b */
    public class b implements InterfaceC4757b {
        public b() {
        }

        @Override // p116f.InterfaceC4757b
        /* JADX INFO: renamed from: a */
        public void mo20142a(@NonNull Context context) {
            AbstractC6693e abstractC6693eM28304s1 = ActivityC6690b.this.m28304s1();
            abstractC6693eM28304s1.mo28345s();
            abstractC6693eM28304s1.mo28348w(ActivityC6690b.this.mo20176A().m20398a("androidx:appcompat"));
        }
    }

    public ActivityC6690b() {
        m28307u1();
    }

    /* JADX INFO: renamed from: A1 */
    public boolean m28298A1() {
        Intent intentMo28305t = mo28305t();
        if (intentMo28305t == null) {
            return false;
        }
        if (!m28301D1(intentMo28305t)) {
            m28300C1(intentMo28305t);
            return true;
        }
        C6967v c6967vM29382d = C6967v.m29382d(this);
        m28308v1(c6967vM29382d);
        m28312y1(c6967vM29382d);
        c6967vM29382d.m29386e();
        try {
            C6947b.m29111s(this);
            return true;
        } catch (IllegalStateException unused) {
            finish();
            return true;
        }
    }

    /* JADX INFO: renamed from: B1 */
    public final boolean m28299B1(KeyEvent keyEvent) {
        return false;
    }

    /* JADX INFO: renamed from: C1 */
    public void m28300C1(@NonNull Intent intent) {
        C6954i.m29151e(this, intent);
    }

    /* JADX INFO: renamed from: D1 */
    public boolean m28301D1(@NonNull Intent intent) {
        return C6954i.m29152f(this, intent);
    }

    @Override // p204j.InterfaceC6691c
    /* JADX INFO: renamed from: L */
    public void mo28302L(@NonNull AbstractC9063b abstractC9063b) {
    }

    @Override // p089e.ActivityC3984p, android.app.Activity
    public void addContentView(View view, ViewGroup.LayoutParams layoutParams) {
        m20186X0();
        m28304s1().mo28337e(view, layoutParams);
    }

    @Override // android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper
    public void attachBaseContext(Context context) {
        super.attachBaseContext(m28304s1().mo28339g(context));
    }

    @Override // android.app.Activity
    public void closeOptionsMenu() {
        AbstractC6689a abstractC6689aM28306t1 = m28306t1();
        if (getWindow().hasFeature(0)) {
            if (abstractC6689aM28306t1 == null || !abstractC6689aM28306t1.m28277f()) {
                super.closeOptionsMenu();
            }
        }
    }

    @Override // p235k2.ActivityC6952g, android.app.Activity, android.view.Window.Callback
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        int keyCode = keyEvent.getKeyCode();
        AbstractC6689a abstractC6689aM28306t1 = m28306t1();
        if (keyCode == 82 && abstractC6689aM28306t1 != null && abstractC6689aM28306t1.m28287p(keyEvent)) {
            return true;
        }
        return super.dispatchKeyEvent(keyEvent);
    }

    @Override // android.app.Activity
    public <T extends View> T findViewById(int i10) {
        return (T) m28304s1().mo28340j(i10);
    }

    @Override // android.app.Activity
    @NonNull
    public MenuInflater getMenuInflater() {
        return m28304s1().mo28343p();
    }

    @Override // android.view.ContextThemeWrapper, android.content.ContextWrapper, android.content.Context
    public Resources getResources() {
        if (this.f25688D == null && C10169g1.m40653c()) {
            this.f25688D = new C10169g1(this, super.getResources());
        }
        Resources resources = this.f25688D;
        return resources == null ? super.getResources() : resources;
    }

    @Override // android.app.Activity
    public void invalidateOptionsMenu() {
        m28304s1().mo28346t();
    }

    @Override // p089e.ActivityC3984p, android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(@NonNull Configuration configuration) {
        super.onConfigurationChanged(configuration);
        m28304s1().mo28347v(configuration);
        if (this.f25688D != null) {
            this.f25688D.updateConfiguration(super.getResources().getConfiguration(), super.getResources().getDisplayMetrics());
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public void onContentChanged() {
        m28313z1();
    }

    @Override // p121f4.ActivityC4929v, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        m28304s1().mo28349x();
    }

    @Override // android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i10, KeyEvent keyEvent) {
        if (m28299B1(keyEvent)) {
            return true;
        }
        return super.onKeyDown(i10, keyEvent);
    }

    @Override // p121f4.ActivityC4929v, p089e.ActivityC3984p, android.app.Activity, android.view.Window.Callback
    public final boolean onMenuItemSelected(int i10, @NonNull MenuItem menuItem) {
        if (super.onMenuItemSelected(i10, menuItem)) {
            return true;
        }
        AbstractC6689a abstractC6689aM28306t1 = m28306t1();
        if (menuItem.getItemId() != 16908332 || abstractC6689aM28306t1 == null || (abstractC6689aM28306t1.mo28280i() & 4) == 0) {
            return false;
        }
        return m28298A1();
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean onMenuOpened(int i10, Menu menu) {
        return super.onMenuOpened(i10, menu);
    }

    @Override // p089e.ActivityC3984p, android.app.Activity, android.view.Window.Callback
    public void onPanelClosed(int i10, @NonNull Menu menu) {
        super.onPanelClosed(i10, menu);
    }

    @Override // android.app.Activity
    public void onPostCreate(Bundle bundle) {
        super.onPostCreate(bundle);
        m28304s1().mo28350y(bundle);
    }

    @Override // p121f4.ActivityC4929v, android.app.Activity
    public void onPostResume() {
        super.onPostResume();
        m28304s1().mo28351z();
    }

    @Override // p121f4.ActivityC4929v, android.app.Activity
    public void onStart() {
        super.onStart();
        m28304s1().mo28328B();
    }

    @Override // p121f4.ActivityC4929v, android.app.Activity
    public void onStop() {
        super.onStop();
        m28304s1().mo28329C();
    }

    @Override // android.app.Activity
    public void onTitleChanged(CharSequence charSequence, int i10) {
        super.onTitleChanged(charSequence, i10);
        m28304s1().mo28336L(charSequence);
    }

    @Override // android.app.Activity
    public void openOptionsMenu() {
        AbstractC6689a abstractC6689aM28306t1 = m28306t1();
        if (getWindow().hasFeature(0)) {
            if (abstractC6689aM28306t1 == null || !abstractC6689aM28306t1.m28288q()) {
                super.openOptionsMenu();
            }
        }
    }

    @Override // p204j.InterfaceC6691c
    /* JADX INFO: renamed from: s */
    public AbstractC9063b mo28303s(@NonNull AbstractC9063b.a aVar) {
        return null;
    }

    @NonNull
    /* JADX INFO: renamed from: s1 */
    public AbstractC6693e m28304s1() {
        if (this.f25687C == null) {
            this.f25687C = AbstractC6693e.m28320h(this, this);
        }
        return this.f25687C;
    }

    @Override // p089e.ActivityC3984p, android.app.Activity
    public void setContentView(int i10) {
        m20186X0();
        m28304s1().mo28331G(i10);
    }

    @Override // android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper, android.content.Context
    public void setTheme(int i10) {
        super.setTheme(i10);
        m28304s1().mo28335K(i10);
    }

    @Override // p235k2.C6967v.a
    /* JADX INFO: renamed from: t */
    public Intent mo28305t() {
        return C6954i.m29147a(this);
    }

    /* JADX INFO: renamed from: t1 */
    public AbstractC6689a m28306t1() {
        return m28304s1().mo28344r();
    }

    /* JADX INFO: renamed from: u1 */
    public final void m28307u1() {
        mo20176A().m20400c("androidx:appcompat", new a());
        m20178N0(new b());
    }

    /* JADX INFO: renamed from: v1 */
    public void m28308v1(@NonNull C6967v c6967v) {
        c6967v.m29384b(this);
    }

    /* JADX INFO: renamed from: w1 */
    public void m28309w1(@NonNull C11587j c11587j) {
    }

    @Override // p204j.InterfaceC6691c
    /* JADX INFO: renamed from: x */
    public void mo28310x(@NonNull AbstractC9063b abstractC9063b) {
    }

    /* JADX INFO: renamed from: x1 */
    public void m28311x1(int i10) {
    }

    /* JADX INFO: renamed from: y1 */
    public void m28312y1(@NonNull C6967v c6967v) {
    }

    @Deprecated
    /* JADX INFO: renamed from: z1 */
    public void m28313z1() {
    }

    @Override // p089e.ActivityC3984p, android.app.Activity
    public void setContentView(View view) {
        m20186X0();
        m28304s1().mo28332H(view);
    }

    @Override // p089e.ActivityC3984p, android.app.Activity
    public void setContentView(View view, ViewGroup.LayoutParams layoutParams) {
        m20186X0();
        m28304s1().mo28333I(view, layoutParams);
    }
}
