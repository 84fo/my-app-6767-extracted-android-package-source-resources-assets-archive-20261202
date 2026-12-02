package com.roblox.client;

import android.content.Intent;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import bh.C1250b1;
import bh.C1288m0;
import bh.C1291n0;
import bh.C1297p0;
import bh.C1303r0;
import cm.EnumC1675a;
import lk.C7601f;
import mw.InterfaceC8433j;
import org.greenrobot.eventbus.ThreadMode;
import p104eh.C4271u0;
import p593yh.C13268g;

/* JADX INFO: loaded from: classes2.dex */
public class NotificationStreamActivity extends RobloxWebActivity {

    /* JADX INFO: renamed from: com.roblox.client.NotificationStreamActivity$a */
    public class MenuItemOnMenuItemClickListenerC2924a implements MenuItem.OnMenuItemClickListener {
        public MenuItemOnMenuItemClickListenerC2924a() {
        }

        @Override // android.view.MenuItem.OnMenuItemClickListener
        public boolean onMenuItemClick(MenuItem menuItem) {
            NotificationStreamActivity.this.m15166n2("SETTINGS_TAG", C1250b1.m6765X());
            return false;
        }
    }

    /* JADX INFO: renamed from: com.roblox.client.NotificationStreamActivity$b */
    public static /* synthetic */ class C2925b {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f11490a;

        static {
            int[] iArr = new int[EnumC1675a.values().length];
            f11490a = iArr;
            try {
                iArr[EnumC1675a.LIGHT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f11490a[EnumC1675a.CLASSIC.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f11490a[EnumC1675a.DARK.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    /* JADX INFO: renamed from: o2 */
    private void m15164o2(Menu menu, MenuInflater menuInflater) {
        int i10;
        menuInflater.inflate(C1297p0.f5361d, menu);
        MenuItem menuItemFindItem = menu.findItem(C1291n0.f5271d);
        int i11 = C2925b.f11490a[new C7601f().getTheme().ordinal()];
        if (i11 != 1) {
            i10 = i11 != 2 ? C1288m0.f5231u : C1288m0.f5230t;
        } else {
            i10 = C1288m0.f5232v;
        }
        menuItemFindItem.setIcon(i10);
        menuItemFindItem.setOnMenuItemClickListener(new MenuItemOnMenuItemClickListenerC2924a());
    }

    @Override // com.roblox.client.RobloxWebActivity, com.roblox.client.AbstractActivityC2931a, lk.C7600e.b
    /* JADX INFO: renamed from: g0 */
    public void mo6937g0(EnumC1675a enumC1675a) {
        Menu menu = this.f11508U.getMenu();
        menu.clear();
        m15164o2(menu, getMenuInflater());
        super.mo6937g0(enumC1675a);
    }

    @Override // com.roblox.client.RobloxWebActivity
    /* JADX INFO: renamed from: m2 */
    public C4271u0.b mo15165m2() {
        return C4271u0.b.NOTIFICATION_STREAM_ACTIVITY;
    }

    /* JADX INFO: renamed from: n2 */
    public void m15166n2(String str, String str2) {
        Intent intent = new Intent();
        intent.putExtra("FEATURE_EXTRA", str);
        intent.putExtra("PATH_EXTRA", str2);
        setResult(-1, intent);
        finish();
    }

    @Override // com.roblox.client.RobloxWebActivity, com.roblox.client.AbstractActivityC2931a, com.roblox.client.AbstractActivityC2942b, p121f4.ActivityC4929v, p089e.ActivityC3984p, p235k2.ActivityC6952g, android.app.Activity
    public void onCreate(Bundle bundle) {
        Intent intent = getIntent();
        if (intent != null) {
            intent.putExtra("URL_EXTRA", C1250b1.m6825y0());
            intent.putExtra("TITLE_EXTRA", getString(C1303r0.f5391H));
        }
        super.onCreate(bundle);
        m15164o2(this.f11508U.getMenu(), getMenuInflater());
    }

    @Override // com.roblox.client.RobloxWebActivity
    @InterfaceC8433j(threadMode = ThreadMode.MAIN)
    public void onNavigateToFeatureEvent(C13268g c13268g) {
        m15166n2(c13268g.f48553a, c13268g.f48554b);
    }
}
