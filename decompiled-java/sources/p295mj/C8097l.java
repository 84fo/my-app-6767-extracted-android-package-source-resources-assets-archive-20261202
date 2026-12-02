package p295mj;

import android.app.Activity;
import android.view.WindowManager;
import android.widget.TextView;
import androidx.appcompat.app.DialogInterfaceC0220a;
import bh.C1303r0;
import bi.C1336h;
import com.github.luben.zstd.BuildConfig;
import com.roblox.client.AbstractActivityC2942b;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p340ok.C9721q;
import p638kotlin.Metadata;
import p638kotlin.jvm.internal.Intrinsics;
import p638kotlin.text.StringsKt;
import pk.C10059b;
import pk.C10060c;

/* JADX INFO: renamed from: mj.l */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m29991d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\r\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J)\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0007¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\u000e\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\bH\u0007¢\u0006\u0004\b\u000e\u0010\u000fJ\u0019\u0010\u0011\u001a\u00020\u00102\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0002¢\u0006\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, m29992d2 = {"Lmj/l;", BuildConfig.FLAVOR, "<init>", "()V", "Landroid/app/Activity;", "activity", "Lmj/p;", "result", BuildConfig.FLAVOR, "productId", BuildConfig.FLAVOR, "c", "(Landroid/app/Activity;Lmj/p;Ljava/lang/CharSequence;)V", "message", "b", "(Landroid/app/Activity;Ljava/lang/CharSequence;)V", BuildConfig.FLAVOR, "a", "(Ljava/lang/CharSequence;)Z", "NativeShell_googleProdRelease"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C8097l {

    /* JADX INFO: renamed from: a */
    @NotNull
    public static final C8097l f30287a = new C8097l();

    /* JADX INFO: renamed from: b */
    public static final void m32928b(@NotNull Activity activity, @NotNull CharSequence message) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(message, "message");
        DialogInterfaceC0220a dialogInterfaceC0220aM784a = new DialogInterfaceC0220a.a(activity).m784a();
        Intrinsics.checkNotNullExpressionValue(dialogInterfaceC0220aM784a, "create(...)");
        TextView textView = new TextView(activity);
        String string = activity.getString(C1303r0.f5429W);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        int iN0 = StringsKt.m30508n0(message.toString(), string, 0, false, 6, null);
        C10059b.m40153b(textView, message.toString(), new C10060c(activity, null, string, iN0, iN0 + string.length()));
        textView.setTextSize(20.0f);
        textView.setEllipsize(null);
        dialogInterfaceC0220aM784a.m783w(textView, 150, 100, 150, 100);
        dialogInterfaceC0220aM784a.setCanceledOnTouchOutside(true);
        try {
            dialogInterfaceC0220aM784a.show();
        } catch (WindowManager.BadTokenException e10) {
            C9721q.m38951k("PurchaseHelper", "Unable to show contact support dialog: " + e10.getMessage());
        }
    }

    /* JADX INFO: renamed from: c */
    public static final void m32929c(@NotNull Activity activity, @NotNull AbstractC8101p result, @Nullable CharSequence productId) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(result, "result");
        boolean zM32930a = f30287a.m32930a(productId);
        C9721q.m38942b("PurchaseHelper", "isBonusItemEnabled = " + zM32930a);
        CharSequence charSequenceMo32935c = result.mo32935c(activity);
        if (result.mo32937f()) {
            Intrinsics.checkNotNull(charSequenceMo32935c);
            m32928b(activity, charSequenceMo32935c);
            return;
        }
        if (!(activity instanceof AbstractActivityC2942b)) {
            C9721q.m38951k("PurchaseHelper", "Purchase finished dialog requires a RobloxBaseActivity.");
            return;
        }
        if (!zM32930a) {
            ((AbstractActivityC2942b) activity).m15331V(charSequenceMo32935c.toString());
            return;
        }
        String string = activity.getString(C1303r0.f5384E1);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        String string2 = activity.getString(C1303r0.f5381D1);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        ((AbstractActivityC2942b) activity).m15323F1(string2, string);
    }

    /* JADX INFO: renamed from: a */
    public final boolean m32930a(CharSequence productId) {
        if (!C1336h.m7066a().mo7363p5() || productId == null) {
            return false;
        }
        String strMo7187R0 = C1336h.m7066a().mo7187R0();
        Intrinsics.checkNotNullExpressionValue(strMo7187R0, "UpsellRobuxBonusItemProductIdList(...)");
        return StringsKt.m30482a0(strMo7187R0, productId, false, 2, null);
    }
}
