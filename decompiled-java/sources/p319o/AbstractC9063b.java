package p319o;

import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;

/* JADX INFO: renamed from: o.b */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC9063b {

    /* JADX INFO: renamed from: a */
    public Object f34478a;

    /* JADX INFO: renamed from: b */
    public boolean f34479b;

    /* JADX INFO: renamed from: o.b$a */
    public interface a {
        /* JADX INFO: renamed from: a */
        boolean mo28425a(AbstractC9063b abstractC9063b, Menu menu);

        /* JADX INFO: renamed from: b */
        void mo28426b(AbstractC9063b abstractC9063b);

        /* JADX INFO: renamed from: c */
        boolean mo28427c(AbstractC9063b abstractC9063b, MenuItem menuItem);

        /* JADX INFO: renamed from: d */
        boolean mo28428d(AbstractC9063b abstractC9063b, Menu menu);
    }

    /* JADX INFO: renamed from: c */
    public abstract void mo28511c();

    /* JADX INFO: renamed from: d */
    public abstract View mo28512d();

    /* JADX INFO: renamed from: e */
    public abstract Menu mo28513e();

    /* JADX INFO: renamed from: f */
    public abstract MenuInflater mo28514f();

    /* JADX INFO: renamed from: g */
    public abstract CharSequence mo28515g();

    /* JADX INFO: renamed from: h */
    public Object m37051h() {
        return this.f34478a;
    }

    /* JADX INFO: renamed from: i */
    public abstract CharSequence mo28516i();

    /* JADX INFO: renamed from: j */
    public boolean m37052j() {
        return this.f34479b;
    }

    /* JADX INFO: renamed from: k */
    public abstract void mo28517k();

    /* JADX INFO: renamed from: l */
    public abstract boolean mo28518l();

    /* JADX INFO: renamed from: m */
    public abstract void mo28519m(View view);

    /* JADX INFO: renamed from: n */
    public abstract void mo28520n(int i10);

    /* JADX INFO: renamed from: o */
    public abstract void mo28521o(CharSequence charSequence);

    /* JADX INFO: renamed from: p */
    public void m37053p(Object obj) {
        this.f34478a = obj;
    }

    /* JADX INFO: renamed from: q */
    public abstract void mo28522q(int i10);

    /* JADX INFO: renamed from: r */
    public abstract void mo28523r(CharSequence charSequence);

    /* JADX INFO: renamed from: s */
    public void mo28524s(boolean z10) {
        this.f34479b = z10;
    }
}
