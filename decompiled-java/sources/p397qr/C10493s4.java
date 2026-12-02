package p397qr;

import android.graphics.Bitmap;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import bs.C1400d;
import com.withpersona.sdk2.inquiry.network.dto.p053ui.components.QRCode;
import com.withpersona.sdk2.inquiry.network.dto.p053ui.styling.StyleElements;
import java.util.HashMap;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p531wg.C12583b;
import p592yg.C13261a;
import p634zt.C13944l;
import p638kotlin.Metadata;
import p638kotlin.Unit;
import p638kotlin.jvm.functions.Function0;
import p638kotlin.jvm.internal.Intrinsics;
import vg.C12105c;
import vg.EnumC12103a;
import vg.EnumC12104b;

/* JADX INFO: renamed from: qr.s4 */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m29991d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a#\u0010\u0006\u001a\u0004\u0018\u00010\u0005*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m29992d2 = {"Lqr/q4;", "Lqr/z5;", "uiComponentHelper", "Lcom/withpersona/sdk2/inquiry/network/dto/ui/components/QRCode;", "config", "Landroid/widget/ImageView;", "b", "(Lqr/q4;Lqr/z5;Lcom/withpersona/sdk2/inquiry/network/dto/ui/components/QRCode;)Landroid/widget/ImageView;", "ui-step-renderer_release"}, m29993k = 2, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C10493s4 {

    /* JADX INFO: renamed from: qr.s4$a */
    @Metadata(m29993k = 3, m29994mv = {2, 2, 0}, m29996xi = 48)
    public static final /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f39350a;

        static {
            int[] iArr = new int[StyleElements.PositionType.values().length];
            try {
                iArr[StyleElements.PositionType.START.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[StyleElements.PositionType.CENTER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[StyleElements.PositionType.END.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f39350a = iArr;
        }
    }

    @Nullable
    /* JADX INFO: renamed from: b */
    public static final ImageView m41682b(@NotNull QRCodeComponent qRCodeComponent, @NotNull C10543z5 uiComponentHelper, @NotNull final QRCode config) {
        String value;
        Intrinsics.checkNotNullParameter(qRCodeComponent, "<this>");
        Intrinsics.checkNotNullParameter(uiComponentHelper, "uiComponentHelper");
        Intrinsics.checkNotNullParameter(config, "config");
        QRCode.Attributes attributes = config.getAttributes();
        if (attributes != null && (value = attributes.getValue()) != null) {
            int width = qRCodeComponent.getWidth();
            HashMap map = new HashMap();
            map.put(EnumC12104b.MARGIN, 0);
            try {
                C12583b c12583bM50691a = new C13261a().m50691a(value, EnumC12103a.QR_CODE, width, width, map);
                Integer strokeColor = config.getStrokeColor();
                int iIntValue = strokeColor != null ? strokeColor.intValue() : -16777216;
                Integer fillColor = config.getFillColor();
                int iIntValue2 = fillColor != null ? fillColor.intValue() : -1;
                Bitmap bitmapCreateBitmap = Bitmap.createBitmap(width, width, Bitmap.Config.RGB_565);
                for (int i10 = 0; i10 < width; i10++) {
                    for (int i11 = 0; i11 < width; i11++) {
                        bitmapCreateBitmap.setPixel(i10, i11, c12583bM50691a.m48171c(i10, i11) ? iIntValue : iIntValue2);
                    }
                }
                Intrinsics.checkNotNullExpressionValue(bitmapCreateBitmap, "also(...)");
                final ImageView imageView = new ImageView(uiComponentHelper.getContext());
                imageView.setImageBitmap(bitmapCreateBitmap);
                uiComponentHelper.m41740d(new Function0() { // from class: qr.r4
                    @Override // p638kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C10493s4.m41683c(config, imageView);
                    }
                });
                return imageView;
            } catch (C12105c unused) {
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: c */
    public static final Unit m41683c(QRCode qRCode, ImageView imageView) {
        float f10;
        StyleElements.SizeSet margin = qRCode.getMargin();
        if (margin != null) {
            C1400d.m7632c(imageView, margin);
        }
        ViewGroup.LayoutParams layoutParams = imageView.getLayoutParams();
        StyleElements.PositionType justification = qRCode.getJustification();
        if (justification != null && (layoutParams instanceof ConstraintLayout.C0315b)) {
            ConstraintLayout.C0315b c0315b = (ConstraintLayout.C0315b) layoutParams;
            ((ViewGroup.MarginLayoutParams) c0315b).width = -2;
            int i10 = a.f39350a[justification.ordinal()];
            if (i10 == 1) {
                f10 = 0.0f;
            } else if (i10 == 2) {
                f10 = 0.5f;
            } else {
                if (i10 != 3) {
                    throw new C13944l();
                }
                f10 = 1.0f;
            }
            c0315b.f1658G = f10;
        }
        imageView.setLayoutParams(layoutParams);
        return Unit.f28062a;
    }
}
