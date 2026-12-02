package fi;

import android.content.Context;
import com.github.luben.zstd.BuildConfig;
import com.roblox.client.RbxKeyboard;
import com.roblox.platform.util.DeviceUtils;
import p105ei.InterfaceC4325x0;

/* JADX INFO: renamed from: fi.a */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC5220a implements InterfaceC4325x0 {

    /* JADX INFO: renamed from: a */
    public final String f20719a = "rbx.glview.text";

    /* JADX INFO: renamed from: b */
    public RbxKeyboard f20720b;

    public AbstractC5220a(RbxKeyboard rbxKeyboard) {
        this.f20720b = rbxKeyboard;
        rbxKeyboard.setVisibility(8);
        this.f20720b.setImeOptions(268435460);
        this.f20720b.setSingleLine(true);
        this.f20720b.setText(BuildConfig.FLAVOR);
        this.f20720b.m15169f();
    }

    /* JADX INFO: renamed from: f */
    public Context m24235f() {
        return this.f20720b.getContext();
    }

    /* JADX INFO: renamed from: g */
    public float m24236g() {
        return DeviceUtils.getScreenDensity(m24235f());
    }

    /* JADX INFO: renamed from: h */
    public long m24237h() {
        return this.f20720b.getCurrentTextBox();
    }

    /* JADX INFO: renamed from: i */
    public void m24238i(String str) {
        if (this.f20720b.getText().toString().equals(str)) {
            return;
        }
        this.f20720b.setText(str);
        this.f20720b.setSelection(str.length());
    }

    /* JADX INFO: renamed from: j */
    public void m24239j() {
        this.f20720b.m15174k();
    }
}
