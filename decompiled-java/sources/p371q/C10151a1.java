package p371q;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import androidx.annotation.NonNull;
import java.lang.ref.WeakReference;

/* JADX INFO: renamed from: q.a1 */
/* JADX INFO: loaded from: classes.dex */
public class C10151a1 extends C10197t0 {

    /* JADX INFO: renamed from: b */
    public final WeakReference<Context> f38141b;

    public C10151a1(@NonNull Context context, @NonNull Resources resources) {
        super(resources);
        this.f38141b = new WeakReference<>(context);
    }

    @Override // android.content.res.Resources
    public Drawable getDrawable(int i10) {
        Drawable drawableM40847a = m40847a(i10);
        Context context = this.f38141b.get();
        if (drawableM40847a != null && context != null) {
            C10195s0.m40816g().m40836w(context, i10, drawableM40847a);
        }
        return drawableM40847a;
    }
}
