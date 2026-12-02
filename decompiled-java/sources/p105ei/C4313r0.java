package p105ei;

import android.widget.FrameLayout;
import bh.C1267f2;
import bi.C1336h;
import com.roblox.client.RbxKeyboard;
import com.roblox.engine.jni.NativeGLInterface;
import com.roblox.engine.jni.model.NativeTextBoxInfo;
import fi.AbstractC5220a;
import java.util.Objects;
import p340ok.C9721q;

/* JADX INFO: renamed from: ei.r0 */
/* JADX INFO: loaded from: classes2.dex */
public class C4313r0 extends AbstractC5220a {

    /* JADX INFO: renamed from: c */
    public NativeTextBoxInfo f17754c;

    public C4313r0(RbxKeyboard rbxKeyboard) {
        super(rbxKeyboard);
    }

    @Override // p105ei.InterfaceC4325x0
    /* JADX INFO: renamed from: a */
    public void mo15602a() {
        C9721q.m38942b("rbx.glview.text", "hideKeyboard()");
        this.f20720b.m15168e();
        this.f20720b.setInputType(0);
        this.f17754c = null;
    }

    @Override // p105ei.InterfaceC4325x0
    /* JADX INFO: renamed from: b */
    public void mo15603b(long j10, boolean z10, String str, NativeTextBoxInfo nativeTextBoxInfo) {
        C9721q.m38942b("rbx.glview.text", "showKeyboard() " + str);
        this.f20720b.setCurrentTextBox(j10);
        if (C1336h.m7066a().mo7133J2()) {
            this.f20720b.m15172i(nativeTextBoxInfo, str);
        }
        this.f20720b.setText(str);
        if (z10) {
            this.f17754c = nativeTextBoxInfo;
            m21209k(nativeTextBoxInfo, this.f20720b);
        }
        if (C1336h.m7066a().mo7069A1() && nativeTextBoxInfo == null) {
            this.f20720b.setInputType(1);
            this.f20720b.setImeOptions(268435460);
        }
        this.f20720b.setVisibility(0);
        this.f20720b.requestFocus();
        C1267f2.m6851k(this.f20720b, 2);
        this.f20720b.setSelection(str.length());
        m24239j();
    }

    @Override // p105ei.InterfaceC4325x0
    /* JADX INFO: renamed from: c */
    public void mo15604c() {
        NativeTextBoxInfo nativeTextBoxInfoNativeGetTextBoxInfo = NativeGLInterface.nativeGetTextBoxInfo();
        if (nativeTextBoxInfoNativeGetTextBoxInfo != null) {
            C9721q.m38942b("rbx.glview.text", "onLuaTextBoxPropertyChanged() x:" + nativeTextBoxInfoNativeGetTextBoxInfo.f12688x + " y:" + nativeTextBoxInfoNativeGetTextBoxInfo.f12689y + " width:" + nativeTextBoxInfoNativeGetTextBoxInfo.width + " height:" + nativeTextBoxInfoNativeGetTextBoxInfo.height + " fontSize:" + nativeTextBoxInfoNativeGetTextBoxInfo.fontSize);
        }
        if (Objects.equals(nativeTextBoxInfoNativeGetTextBoxInfo, this.f17754c)) {
            return;
        }
        this.f17754c = nativeTextBoxInfoNativeGetTextBoxInfo;
        m21209k(nativeTextBoxInfoNativeGetTextBoxInfo, this.f20720b);
        this.f20720b.requestFocus();
    }

    @Override // p105ei.InterfaceC4325x0
    /* JADX INFO: renamed from: d */
    public void mo15605d(String str) {
        m24238i(str);
    }

    @Override // p105ei.InterfaceC4325x0
    /* JADX INFO: renamed from: e */
    public void mo15606e() {
        RbxKeyboard rbxKeyboard = this.f20720b;
        if (rbxKeyboard != null) {
            rbxKeyboard.m15171h();
        }
    }

    /* JADX INFO: renamed from: k */
    public final void m21209k(NativeTextBoxInfo nativeTextBoxInfo, RbxKeyboard rbxKeyboard) {
        m21210l(nativeTextBoxInfo, rbxKeyboard);
        if (nativeTextBoxInfo != null) {
            rbxKeyboard.m15175l(nativeTextBoxInfo);
            rbxKeyboard.m15176m(nativeTextBoxInfo.font, nativeTextBoxInfo.fontSize, m24236g());
        }
        rbxKeyboard.setVisibility(0);
    }

    /* JADX INFO: renamed from: l */
    public final void m21210l(NativeTextBoxInfo nativeTextBoxInfo, RbxKeyboard rbxKeyboard) {
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) rbxKeyboard.getLayoutParams();
        float fM24236g = m24236g();
        float f10 = (nativeTextBoxInfo != null ? nativeTextBoxInfo.f12688x : 0.0f) * fM24236g;
        float f11 = (nativeTextBoxInfo != null ? nativeTextBoxInfo.f12689y : 0.0f) * fM24236g;
        float f12 = (nativeTextBoxInfo != null ? nativeTextBoxInfo.width : 0.0f) * fM24236g;
        float f13 = nativeTextBoxInfo != null ? nativeTextBoxInfo.height : 0.0f;
        layoutParams.topMargin = (int) f11;
        layoutParams.width = (int) f12;
        layoutParams.height = (int) (f13 * fM24236g);
        layoutParams.leftMargin = (int) f10;
        rbxKeyboard.setLayoutParams(layoutParams);
        if (nativeTextBoxInfo != null) {
            rbxKeyboard.setPadding((int) (nativeTextBoxInfo.paddingLeft * fM24236g), (int) (nativeTextBoxInfo.paddingTop * fM24236g), (int) (nativeTextBoxInfo.paddingRight * fM24236g), (int) (fM24236g * nativeTextBoxInfo.paddingBottom));
        } else {
            rbxKeyboard.setPadding(0, 0, 0, 0);
        }
    }
}
