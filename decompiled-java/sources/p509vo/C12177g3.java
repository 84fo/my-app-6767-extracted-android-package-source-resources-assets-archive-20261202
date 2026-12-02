package p509vo;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.GradientDrawable;
import com.github.luben.zstd.BuildConfig;
import org.jetbrains.annotations.NotNull;
import p226jq.C6904a;
import p226jq.C6905b;
import p226jq.C6906c;
import p226jq.C6912i;
import p261l2.C7418b;
import p571xq.C12957z;
import p634zt.C13944l;
import p638kotlin.Metadata;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: vo.g3 */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m29991d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a!\u0010\u0006\u001a\u00020\u0005*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007\u001a\u001b\u0010\u000b\u001a\u00020\n*\u00020\u00002\b\b\u0001\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, m29992d2 = {"Landroid/content/Context;", "Lvo/y3$f;", "overlay", "Lvo/d3$e;", "captureSide", "Lvo/j3;", "b", "(Landroid/content/Context;Lvo/y3$f;Lvo/d3$e;)Lvo/j3;", BuildConfig.FLAVOR, "attr", "Landroid/graphics/drawable/GradientDrawable;", "a", "(Landroid/content/Context;I)Landroid/graphics/drawable/GradientDrawable;", "government-id_release"}, m29993k = 2, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C12177g3 {
    @NotNull
    /* JADX INFO: renamed from: a */
    public static final GradientDrawable m47166a(@NotNull Context context, int i10) {
        Intrinsics.checkNotNullParameter(context, "<this>");
        float dimension = context.getResources().getDimension(C6906c.f27209c);
        int dimensionPixelSize = context.getResources().getDimensionPixelSize(C6906c.f27210d);
        int iM30983c = C7418b.m30983c(context, C6905b.f27206e);
        Integer numM49559f = C12957z.m49559f(context, i10, null, false, 6, null);
        if (numM49559f != null) {
            int iIntValue = numM49559f.intValue();
            int[] Pi2IdFrame = C6912i.f27288a;
            Intrinsics.checkNotNullExpressionValue(Pi2IdFrame, "Pi2IdFrame");
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(iIntValue, Pi2IdFrame);
            dimension = typedArrayObtainStyledAttributes.getDimension(C6912i.f27289b, dimension);
            dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(C6912i.f27291d, dimensionPixelSize);
            iM30983c = typedArrayObtainStyledAttributes.getColor(C6912i.f27290c, iM30983c);
            typedArrayObtainStyledAttributes.recycle();
        }
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setCornerRadius(dimension);
        gradientDrawable.setStroke(dimensionPixelSize, iM30983c);
        return gradientDrawable;
    }

    @NotNull
    /* JADX INFO: renamed from: b */
    public static final OverlayAssets m47167b(@NotNull Context context, @NotNull InterfaceC12267y3.f overlay, @NotNull IdConfig.e captureSide) {
        int resourceId;
        int resourceId2;
        int i10;
        Intrinsics.checkNotNullParameter(context, "<this>");
        Intrinsics.checkNotNullParameter(overlay, "overlay");
        Intrinsics.checkNotNullParameter(captureSide, "captureSide");
        InterfaceC12267y3.f.e eVar = InterfaceC12267y3.f.e.f45132a;
        if (Intrinsics.m30301c(overlay, eVar)) {
            resourceId = C12222p3.f44910c;
        } else if (Intrinsics.m30301c(overlay, InterfaceC12267y3.f.a.f45127a)) {
            resourceId = C12222p3.f44908a;
        } else {
            if (!Intrinsics.m30301c(overlay, InterfaceC12267y3.f.b.f45128a) && !(overlay instanceof InterfaceC12267y3.f.c) && !Intrinsics.m30301c(overlay, InterfaceC12267y3.f.d.f45131a) && !Intrinsics.m30301c(overlay, InterfaceC12267y3.f.C14263f.f45133a)) {
                throw new C13944l();
            }
            resourceId = captureSide == IdConfig.e.Back ? C12222p3.f44908a : C12222p3.f44909b;
        }
        if (Intrinsics.m30301c(overlay, eVar)) {
            resourceId2 = C12207m3.f44734j;
        } else if (Intrinsics.m30301c(overlay, InterfaceC12267y3.f.a.f45127a)) {
            resourceId2 = C12207m3.f44725a;
        } else if (Intrinsics.m30301c(overlay, InterfaceC12267y3.f.C14263f.f45133a)) {
            resourceId2 = C12207m3.f44726b;
        } else if (Intrinsics.m30301c(overlay, InterfaceC12267y3.f.b.f45128a)) {
            resourceId2 = C12207m3.f44730f;
        } else {
            if (!(overlay instanceof InterfaceC12267y3.f.c) && !Intrinsics.m30301c(overlay, InterfaceC12267y3.f.d.f45131a)) {
                throw new C13944l();
            }
            resourceId2 = C12207m3.f44731g;
        }
        if (Intrinsics.m30301c(overlay, eVar)) {
            i10 = C6904a.f27191j;
        } else if (Intrinsics.m30301c(overlay, InterfaceC12267y3.f.a.f45127a)) {
            i10 = C6904a.f27187f;
        } else {
            if (!Intrinsics.m30301c(overlay, InterfaceC12267y3.f.b.f45128a) && !(overlay instanceof InterfaceC12267y3.f.c) && !Intrinsics.m30301c(overlay, InterfaceC12267y3.f.d.f45131a) && !Intrinsics.m30301c(overlay, InterfaceC12267y3.f.C14263f.f45133a)) {
                throw new C13944l();
            }
            i10 = C6904a.f27190i;
        }
        Integer numM49559f = C12957z.m49559f(context, i10, null, false, 6, null);
        if (numM49559f != null) {
            int iIntValue = numM49559f.intValue();
            int[] Pi2IdFrameGuideAssets = C6912i.f27292e;
            Intrinsics.checkNotNullExpressionValue(Pi2IdFrameGuideAssets, "Pi2IdFrameGuideAssets");
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(iIntValue, Pi2IdFrameGuideAssets);
            resourceId = typedArrayObtainStyledAttributes.getResourceId(C6912i.f27293f, resourceId);
            resourceId2 = typedArrayObtainStyledAttributes.getResourceId(C6912i.f27294g, resourceId2);
            typedArrayObtainStyledAttributes.recycle();
        }
        return new OverlayAssets(resourceId, resourceId2);
    }
}
