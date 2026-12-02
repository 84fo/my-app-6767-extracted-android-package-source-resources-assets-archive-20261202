package com.roblox.client;

import android.app.KeyguardManager;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.view.C0400o0;
import androidx.core.view.InterfaceC0419y;
import androidx.core.view.WindowInsetsCompat;
import bh.C1291n0;
import bh.C1294o0;
import bi.C1336h;
import com.roblox.client.IncomingCallActivity;
import mh.C8064a;
import mh.C8065b;
import mw.C8426c;
import mw.InterfaceC8433j;
import org.greenrobot.eventbus.ThreadMode;
import p043c7.ImageViewTarget;
import p089e.C3995u0;
import p089e.C4000x;
import p204j.ActivityC6690b;
import p265l6.C7447d0;
import p276lm.C7615g;
import p533wi.C12596f;
import p584y6.ImageRequest;
import p593yh.C13263b;

/* JADX INFO: loaded from: classes2.dex */
public class IncomingCallActivity extends ActivityC6690b implements C7615g.a {

    /* JADX INFO: renamed from: E */
    public long f11481E;

    /* JADX INFO: renamed from: F */
    public String f11482F;

    /* JADX INFO: renamed from: G */
    public ImageView f11483G;

    /* JADX INFO: renamed from: H */
    public TextView f11484H;

    /* JADX INFO: renamed from: F1 */
    public static /* synthetic */ WindowInsetsCompat m15150F1(int i10, View view, WindowInsetsCompat windowInsetsCompat) {
        view.setPadding(view.getPaddingLeft(), view.getPaddingTop(), view.getPaddingRight(), i10 + windowInsetsCompat.getInsets(WindowInsetsCompat.Type.systemBars()).bottom);
        return windowInsetsCompat;
    }

    /* JADX INFO: renamed from: H1 */
    public static Intent m15152H1(Context context, Intent intent, Intent intent2, long j10, String str, boolean z10) {
        return new Intent(context, (Class<?>) IncomingCallActivity.class).putExtra("EXTRA_ACCEPT_INTENT", intent).putExtra("EXTRA_IS_ACCEPT_ENABLED", z10).putExtra("EXTRA_DECLINE_INTENT", intent2).putExtra("EXTRA_CALLER_ID", j10).putExtra("EXTRA_CALLER_COMBINED_NAME", str);
    }

    @Override // p276lm.C7615g.a
    /* JADX INFO: renamed from: C */
    public void mo15153C(String str, boolean z10) {
    }

    /* JADX INFO: renamed from: I1 */
    public final /* synthetic */ void m15154I1(Intent intent, View view) {
        if (intent != null) {
            sendBroadcast(intent);
        }
        finish();
    }

    /* JADX INFO: renamed from: J1 */
    public final /* synthetic */ void m15155J1(Intent intent, boolean z10, View view) {
        if (intent != null) {
            if (z10) {
                startActivity(intent);
                ((KeyguardManager) getSystemService("keyguard")).requestDismissKeyguard(this, null);
            } else {
                sendBroadcast(intent);
            }
        }
        finish();
    }

    /* JADX INFO: renamed from: K1 */
    public final void m15156K1(ImageView imageView, String str) {
        C7447d0.m31035a(this).mo31125d(new ImageRequest.a(this).m50267c(str).m50285v(new ImageViewTarget(imageView)).m50266b());
    }

    @Override // p276lm.C7615g.a
    /* JADX INFO: renamed from: U */
    public void mo15157U(String str) {
        finish();
    }

    @Override // p276lm.C7615g.a
    /* JADX INFO: renamed from: m0 */
    public void mo15158m0(String str) {
    }

    @Override // p276lm.C7615g.a
    /* JADX INFO: renamed from: o */
    public void mo15159o(String str, String str2, String str3, String str4, String str5, String str6) {
    }

    @InterfaceC8433j(threadMode = ThreadMode.MAIN)
    public void onAvatarHeadshotsRetrievedEvent(C13263b c13263b) {
        if (c13263b.m50692a().contains(Long.valueOf(this.f11481E))) {
            m15156K1(this.f11483G, C8065b.m32853b().m32856d(this.f11481E).m32844a());
        }
    }

    @Override // p121f4.ActivityC4929v, p089e.ActivityC3984p, p235k2.ActivityC6952g, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        C4000x.m20250b(this, C3995u0.m20226a(0, 0), C3995u0.m20226a(0, 0));
        setContentView(C1294o0.f5329c);
        if (C1336h.m7066a().mo7414x0()) {
            View viewFindViewById = findViewById(C1291n0.f5251M);
            final int paddingBottom = viewFindViewById.getPaddingBottom();
            C0400o0.m2222A0(viewFindViewById, new InterfaceC0419y() { // from class: bh.b0
                @Override // androidx.core.view.InterfaceC0419y
                /* JADX INFO: renamed from: J */
                public final WindowInsetsCompat mo1838J(View view, WindowInsetsCompat windowInsetsCompat) {
                    return IncomingCallActivity.m15150F1(paddingBottom, view, windowInsetsCompat);
                }
            });
        }
        this.f11481E = getIntent().getLongExtra("EXTRA_CALLER_ID", 0L);
        this.f11482F = getIntent().getStringExtra("EXTRA_CALLER_COMBINED_NAME");
        final Intent intent = (Intent) getIntent().getParcelableExtra("EXTRA_ACCEPT_INTENT");
        final boolean booleanExtra = getIntent().getBooleanExtra("EXTRA_IS_ACCEPT_ENABLED", true);
        final Intent intent2 = (Intent) getIntent().getParcelableExtra("EXTRA_DECLINE_INTENT");
        findViewById(C1291n0.f5248J).setOnClickListener(new View.OnClickListener() { // from class: bh.c0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f5134a.m15154I1(intent2, view);
            }
        });
        findViewById(C1291n0.f5247I).setOnClickListener(new View.OnClickListener() { // from class: bh.d0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f5144a.m15155J1(intent, booleanExtra, view);
            }
        });
        ImageView imageView = (ImageView) findViewById(C1291n0.f5249K);
        this.f11483G = imageView;
        imageView.setClipToOutline(true);
        TextView textView = (TextView) findViewById(C1291n0.f5252N);
        this.f11484H = textView;
        textView.setText(this.f11482F);
        if (Build.VERSION.SDK_INT >= 27) {
            setShowWhenLocked(true);
            setTurnScreenOn(true);
        } else {
            getWindow().addFlags(6815873);
        }
        C8426c.m34652d().m34663n(this);
        C7615g.m31501x().m31502g(this);
        if (this.f11481E > 0) {
            C8064a c8064aM32856d = C8065b.m32853b().m32856d(this.f11481E);
            if (c8064aM32856d == null) {
                C12596f.m48206b(this.f11481E);
            } else if (c8064aM32856d.m32844a() == null) {
                C12596f.m48205a(this.f11481E);
            } else {
                m15156K1(this.f11483G, c8064aM32856d.m32844a());
            }
        }
    }

    @Override // p204j.ActivityC6690b, p121f4.ActivityC4929v, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        if (Build.VERSION.SDK_INT >= 27) {
            setShowWhenLocked(false);
            setTurnScreenOn(false);
        } else {
            getWindow().clearFlags(6815873);
        }
        this.f11483G = null;
        this.f11484H = null;
        C8426c.m34652d().m34665p(this);
        C7615g.m31501x().m31518w(this);
    }

    @Override // p276lm.C7615g.a
    /* JADX INFO: renamed from: p */
    public void mo15160p(String str, String str2, String str3, String str4, String str5, String str6) {
    }

    @Override // p276lm.C7615g.a
    /* JADX INFO: renamed from: u */
    public void mo15161u(String str, String str2) {
        finish();
    }
}
