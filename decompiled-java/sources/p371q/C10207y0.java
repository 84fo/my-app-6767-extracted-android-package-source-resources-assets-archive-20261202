package p371q;

import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.AssetManager;
import android.content.res.Resources;
import androidx.annotation.NonNull;
import java.lang.ref.WeakReference;
import java.util.ArrayList;

/* JADX INFO: renamed from: q.y0 */
/* JADX INFO: loaded from: classes.dex */
public class C10207y0 extends ContextWrapper {

    /* JADX INFO: renamed from: c */
    public static final Object f38440c = new Object();

    /* JADX INFO: renamed from: d */
    public static ArrayList<WeakReference<C10207y0>> f38441d;

    /* JADX INFO: renamed from: a */
    public final Resources f38442a;

    /* JADX INFO: renamed from: b */
    public final Resources.Theme f38443b;

    public C10207y0(@NonNull Context context) {
        super(context);
        if (!C10169g1.m40653c()) {
            this.f38442a = new C10151a1(this, context.getResources());
            this.f38443b = null;
            return;
        }
        C10169g1 c10169g1 = new C10169g1(this, context.getResources());
        this.f38442a = c10169g1;
        Resources.Theme themeNewTheme = c10169g1.newTheme();
        this.f38443b = themeNewTheme;
        themeNewTheme.setTo(context.getTheme());
    }

    /* JADX INFO: renamed from: a */
    public static boolean m40889a(@NonNull Context context) {
        return ((context instanceof C10207y0) || (context.getResources() instanceof C10151a1) || (context.getResources() instanceof C10169g1) || !C10169g1.m40653c()) ? false : true;
    }

    /* JADX INFO: renamed from: b */
    public static Context m40890b(@NonNull Context context) {
        if (!m40889a(context)) {
            return context;
        }
        synchronized (f38440c) {
            try {
                ArrayList<WeakReference<C10207y0>> arrayList = f38441d;
                if (arrayList == null) {
                    f38441d = new ArrayList<>();
                } else {
                    for (int size = arrayList.size() - 1; size >= 0; size--) {
                        WeakReference<C10207y0> weakReference = f38441d.get(size);
                        if (weakReference == null || weakReference.get() == null) {
                            f38441d.remove(size);
                        }
                    }
                    for (int size2 = f38441d.size() - 1; size2 >= 0; size2--) {
                        WeakReference<C10207y0> weakReference2 = f38441d.get(size2);
                        C10207y0 c10207y0 = weakReference2 != null ? weakReference2.get() : null;
                        if (c10207y0 != null && c10207y0.getBaseContext() == context) {
                            return c10207y0;
                        }
                    }
                }
                C10207y0 c10207y1 = new C10207y0(context);
                f38441d.add(new WeakReference<>(c10207y1));
                return c10207y1;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public AssetManager getAssets() {
        return this.f38442a.getAssets();
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public Resources getResources() {
        return this.f38442a;
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public Resources.Theme getTheme() {
        Resources.Theme theme = this.f38443b;
        return theme == null ? super.getTheme() : theme;
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public void setTheme(int i10) {
        Resources.Theme theme = this.f38443b;
        if (theme == null) {
            super.setTheme(i10);
        } else {
            theme.applyStyle(i10, true);
        }
    }
}
