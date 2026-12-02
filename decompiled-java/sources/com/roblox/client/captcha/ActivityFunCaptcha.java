package com.roblox.client.captcha;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.util.TypedValue;
import bh.C1285l0;
import bh.C1291n0;
import bh.C1294o0;
import com.google.mlkit.common.MlKitException;
import com.roblox.client.AbstractActivityC2931a;
import p121f4.AbstractC4908k0;
import p273lh.InterfaceC7569a;

/* JADX INFO: loaded from: classes2.dex */
public class ActivityFunCaptcha extends AbstractActivityC2931a implements C2944a.a {
    /* JADX INFO: renamed from: i2 */
    public static Intent m15401i2(Context context, InterfaceC7569a interfaceC7569a) {
        Intent intent = new Intent(context, (Class<?>) ActivityFunCaptcha.class);
        Bundle bundle = new Bundle();
        bundle.putParcelable("captchaConfigKey", interfaceC7569a);
        intent.putExtra("captchaConfigKey", bundle);
        return intent;
    }

    @Override // com.roblox.client.AbstractActivityC2942b
    /* JADX INFO: renamed from: E1 */
    public void mo15322E1() {
    }

    @Override // com.roblox.client.captcha.C2944a.a
    /* JADX INFO: renamed from: X */
    public void mo15402X() {
    }

    @Override // com.roblox.client.captcha.C2944a.a
    /* JADX INFO: renamed from: b0 */
    public void mo15403b0(String str, String str2) {
        m15404j2(MlKitException.NOT_ENOUGH_SPACE);
    }

    @Override // com.roblox.client.captcha.C2944a.a
    public void dismiss() {
        m15404j2(MlKitException.MODEL_HASH_MISMATCH);
    }

    /* JADX INFO: renamed from: j2 */
    public final void m15404j2(int i10) {
        setResult(i10);
        finish();
    }

    @Override // p089e.ActivityC3984p, android.app.Activity
    public void onBackPressed() {
        super.onBackPressed();
        m15404j2(MlKitException.MODEL_HASH_MISMATCH);
    }

    @Override // com.roblox.client.AbstractActivityC2931a, com.roblox.client.AbstractActivityC2942b, p121f4.ActivityC4929v, p089e.ActivityC3984p, p235k2.ActivityC6952g, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(C1294o0.f5327a);
        InterfaceC7569a interfaceC7569a = (InterfaceC7569a) getIntent().getBundleExtra("captchaConfigKey").getParcelable("captchaConfigKey");
        float f10 = getResources().getDisplayMetrics().widthPixels;
        int iApplyDimension = (int) TypedValue.applyDimension(1, getResources().getDimension(C1285l0.f5200a), getResources().getDisplayMetrics());
        int iApplyDimension2 = (int) TypedValue.applyDimension(1, 330.0f, getResources().getDisplayMetrics());
        if (f10 < iApplyDimension) {
            iApplyDimension = (int) f10;
        }
        getWindow().setLayout(iApplyDimension, iApplyDimension2);
        AbstractC4908k0 abstractC4908k0M23624l1 = m23624l1();
        if (abstractC4908k0M23624l1.m23340n0("FragmentFunCaptcha") == null) {
            abstractC4908k0M23624l1.m23348r().m23599b(C1291n0.f5277g, C2944a.m15405K3(interfaceC7569a), "FragmentFunCaptcha").mo23079g();
        }
    }

    @Override // com.roblox.client.AbstractActivityC2931a, com.roblox.client.AbstractActivityC2942b, p204j.ActivityC6690b, p121f4.ActivityC4929v, android.app.Activity
    public void onStart() {
        super.onStart();
    }

    @Override // com.roblox.client.AbstractActivityC2931a, com.roblox.client.AbstractActivityC2942b, p204j.ActivityC6690b, p121f4.ActivityC4929v, android.app.Activity
    public void onStop() {
        super.onStop();
    }
}
