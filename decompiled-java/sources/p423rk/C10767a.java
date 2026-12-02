package p423rk;

import android.R;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.os.Build;
import com.github.luben.zstd.BuildConfig;
import eu.InterfaceC4681b;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p069d7.AbstractC3585c;
import p261l2.C7418b;
import p340ok.C9721q;
import p614z6.Size;
import p634zt.C13946n;
import p634zt.C13947o;
import p638kotlin.Metadata;
import p638kotlin.jvm.internal.DefaultConstructorMarker;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: rk.a */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m29991d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0003\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J \u0010\f\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0096@¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u0012R\u001a\u0010\u0016\u001a\u00020\u00138\u0016X\u0096D¢\u0006\f\n\u0004\b\u000e\u0010\u0014\u001a\u0004\b\u0010\u0010\u0015¨\u0006\u0017"}, m29992d2 = {"Lrk/a;", "Ld7/c;", "Landroid/content/Context;", "context", BuildConfig.FLAVOR, "colorAttr", "<init>", "(Landroid/content/Context;I)V", "Landroid/graphics/Bitmap;", "input", "Lz6/g;", "size", "b", "(Landroid/graphics/Bitmap;Lz6/g;Leu/b;)Ljava/lang/Object;", "c", "()I", "a", "Landroid/content/Context;", "I", BuildConfig.FLAVOR, "Ljava/lang/String;", "()Ljava/lang/String;", "cacheKey", "NativeShell_googleProdRelease"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C10767a extends AbstractC3585c {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final Context context;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final int colorAttr;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final String cacheKey;

    public C10767a(@NotNull Context context, int i10) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
        this.colorAttr = i10;
        this.cacheKey = "FillTransparentBackgroundTransformation";
    }

    @Override // p069d7.AbstractC3585c
    @NotNull
    /* JADX INFO: renamed from: a, reason: from getter */
    public String getCacheKey() {
        return this.cacheKey;
    }

    @Override // p069d7.AbstractC3585c
    @Nullable
    /* JADX INFO: renamed from: b */
    public Object mo19070b(@NotNull Bitmap bitmap, @NotNull Size size, @NotNull InterfaceC4681b<? super Bitmap> interfaceC4681b) {
        int iM42364c = m42364c();
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(bitmap.getWidth(), bitmap.getHeight(), Bitmap.Config.ARGB_8888);
        Intrinsics.checkNotNullExpressionValue(bitmapCreateBitmap, "createBitmap(...)");
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        canvas.drawColor(iM42364c);
        canvas.drawBitmap(bitmap, 0.0f, 0.0f, (Paint) null);
        return bitmapCreateBitmap;
    }

    /* JADX INFO: renamed from: c */
    public final int m42364c() {
        Object objM52691b;
        int iM30983c;
        try {
            C13946n.Companion companion = C13946n.INSTANCE;
            int i10 = this.context.getResources().getConfiguration().uiMode & 48;
            if (i10 == 16) {
                iM30983c = Build.VERSION.SDK_INT >= 34 ? C7418b.m30983c(this.context, R.color.system_background_light) : C7418b.m30983c(this.context, R.color.background_light);
            } else if (i10 != 32) {
                C9721q.m38944d("Unable to get system theme. Falling back to system light background");
                iM30983c = C7418b.m30983c(this.context, R.color.background_light);
            } else {
                iM30983c = Build.VERSION.SDK_INT >= 34 ? C7418b.m30983c(this.context, R.color.system_background_dark) : C7418b.m30983c(this.context, R.color.background_dark);
            }
            objM52691b = C13946n.m52691b(Integer.valueOf(iM30983c));
        } catch (Throwable th2) {
            C13946n.Companion companion2 = C13946n.INSTANCE;
            objM52691b = C13946n.m52691b(C13947o.m52700a(th2));
        }
        Throwable thM52694e = C13946n.m52694e(objM52691b);
        if (thM52694e != null) {
            if (thM52694e instanceof Resources.NotFoundException) {
                C9721q.m38946f("FillTransparentBackgroundTransformation", "Error fetching system theme color", thM52694e);
            } else {
                C9721q.m38946f("FillTransparentBackgroundTransformation", "Unknown error occurred while fetching system theme color", thM52694e);
            }
            C9721q.m38945e("FillTransparentBackgroundTransformation", "Falling back to white background");
            objM52691b = -1;
        }
        return ((Number) objM52691b).intValue();
    }

    public /* synthetic */ C10767a(Context context, int i10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i11 & 2) != 0 ? R.attr.windowBackground : i10);
    }
}
