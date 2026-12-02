package p319o;

import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.AssetManager;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.view.LayoutInflater;
import p183i.C6374i;

/* JADX INFO: renamed from: o.d */
/* JADX INFO: loaded from: classes.dex */
public class C9065d extends ContextWrapper {

    /* JADX INFO: renamed from: f */
    public static Configuration f34480f;

    /* JADX INFO: renamed from: a */
    public int f34481a;

    /* JADX INFO: renamed from: b */
    public Resources.Theme f34482b;

    /* JADX INFO: renamed from: c */
    public LayoutInflater f34483c;

    /* JADX INFO: renamed from: d */
    public Configuration f34484d;

    /* JADX INFO: renamed from: e */
    public Resources f34485e;

    public C9065d() {
        super(null);
    }

    /* JADX INFO: renamed from: e */
    public static boolean m37054e(Configuration configuration) {
        if (configuration == null) {
            return true;
        }
        if (f34480f == null) {
            Configuration configuration2 = new Configuration();
            configuration2.fontScale = 0.0f;
            f34480f = configuration2;
        }
        return configuration.equals(f34480f);
    }

    /* JADX INFO: renamed from: a */
    public void m37055a(Configuration configuration) {
        if (this.f34485e != null) {
            throw new IllegalStateException("getResources() or getAssets() has already been called");
        }
        if (this.f34484d != null) {
            throw new IllegalStateException("Override configuration has already been set");
        }
        this.f34484d = new Configuration(configuration);
    }

    @Override // android.content.ContextWrapper
    public void attachBaseContext(Context context) {
        super.attachBaseContext(context);
    }

    /* JADX INFO: renamed from: b */
    public final Resources m37056b() {
        if (this.f34485e == null) {
            Configuration configuration = this.f34484d;
            if (configuration == null || m37054e(configuration)) {
                this.f34485e = super.getResources();
            } else {
                this.f34485e = createConfigurationContext(this.f34484d).getResources();
            }
        }
        return this.f34485e;
    }

    /* JADX INFO: renamed from: c */
    public int m37057c() {
        return this.f34481a;
    }

    /* JADX INFO: renamed from: d */
    public final void m37058d() {
        boolean z10 = this.f34482b == null;
        if (z10) {
            this.f34482b = getResources().newTheme();
            Resources.Theme theme = getBaseContext().getTheme();
            if (theme != null) {
                this.f34482b.setTo(theme);
            }
        }
        m37059f(this.f34482b, this.f34481a, z10);
    }

    /* JADX INFO: renamed from: f */
    public void m37059f(Resources.Theme theme, int i10, boolean z10) {
        theme.applyStyle(i10, true);
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public AssetManager getAssets() {
        return getResources().getAssets();
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public Resources getResources() {
        return m37056b();
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public Object getSystemService(String str) {
        if (!"layout_inflater".equals(str)) {
            return getBaseContext().getSystemService(str);
        }
        if (this.f34483c == null) {
            this.f34483c = LayoutInflater.from(getBaseContext()).cloneInContext(this);
        }
        return this.f34483c;
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public Resources.Theme getTheme() {
        Resources.Theme theme = this.f34482b;
        if (theme != null) {
            return theme;
        }
        if (this.f34481a == 0) {
            this.f34481a = C6374i.f24440c;
        }
        m37058d();
        return this.f34482b;
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public void setTheme(int i10) {
        if (this.f34481a != i10) {
            this.f34481a = i10;
            m37058d();
        }
    }

    public C9065d(Context context, int i10) {
        super(context);
        this.f34481a = i10;
    }

    public C9065d(Context context, Resources.Theme theme) {
        super(context);
        this.f34482b = theme;
    }
}
