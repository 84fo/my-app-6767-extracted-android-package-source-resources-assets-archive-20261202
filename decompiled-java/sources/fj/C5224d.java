package fj;

import android.R;
import android.content.Intent;
import android.content.res.Resources;
import android.graphics.Point;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.p637lifecycle.InterfaceC0714r;
import bh.C1250b1;
import bh.C1265f0;
import bh.C1267f2;
import bh.C1273h0;
import bh.C1282k0;
import bh.C1285l0;
import bh.C1288m0;
import bh.C1291n0;
import bh.C1297p0;
import bh.C1303r0;
import cl.C1672g;
import cm.EnumC1675a;
import com.roblox.client.NotificationStreamActivity;
import com.roblox.engine.jni.NativeGLInterface;
import com.roblox.platform.util.DeviceUtils;
import lk.C7601f;
import lk.InterfaceC7598c;
import p108el.C4334a;
import p121f4.ActivityC4929v;
import p121f4.ComponentCallbacksC4919q;
import p311nk.C8770c;
import p594yi.C13277e;

/* JADX INFO: renamed from: fj.d */
/* JADX INFO: loaded from: classes2.dex */
public class C5224d {

    /* JADX INFO: renamed from: a */
    public final String f20726a;

    /* JADX INFO: renamed from: b */
    public ActivityC4929v f20727b;

    /* JADX INFO: renamed from: c */
    public InterfaceC7598c f20728c;

    /* JADX INFO: renamed from: d */
    public int f20729d;

    /* JADX INFO: renamed from: e */
    public int f20730e;

    /* JADX INFO: renamed from: f */
    public MenuItem f20731f;

    /* JADX INFO: renamed from: g */
    public TextView f20732g;

    /* JADX INFO: renamed from: fj.d$a */
    public class a implements View.OnClickListener {
        public a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            C5224d.this.m24250e();
        }
    }

    /* JADX INFO: renamed from: fj.d$b */
    public static /* synthetic */ class b {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f20734a;

        static {
            int[] iArr = new int[EnumC1675a.values().length];
            f20734a = iArr;
            try {
                iArr[EnumC1675a.LIGHT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f20734a[EnumC1675a.DARK.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    public C5224d(ComponentCallbacksC4919q componentCallbacksC4919q) {
        this(componentCallbacksC4919q, new C7601f());
    }

    /* JADX INFO: renamed from: a */
    public final int m24246a() {
        if (b.f20734a[this.f20728c.getTheme().ordinal()] != 1) {
            return this.f20730e;
        }
        return -1;
    }

    /* JADX INFO: renamed from: b */
    public final int m24247b() {
        return b.f20734a[this.f20728c.getTheme().ordinal()] != 1 ? C1288m0.f5221k : C1288m0.f5222l;
    }

    /* JADX INFO: renamed from: c */
    public final int m24248c() {
        return b.f20734a[this.f20728c.getTheme().ordinal()] != 1 ? C1288m0.f5233w : C1288m0.f5234x;
    }

    /* JADX INFO: renamed from: d */
    public MenuItem m24249d(Menu menu, MenuInflater menuInflater) {
        menuInflater.inflate(C1297p0.f5358a, menu);
        MenuItem menuItemFindItem = menu.findItem(C1291n0.f5265a);
        this.f20731f = menuItemFindItem;
        View actionView = menuItemFindItem.getActionView();
        ImageView imageView = (ImageView) actionView.findViewById(C1291n0.f5263Y);
        TextView textView = (TextView) actionView.findViewById(C1291n0.f5264Z);
        this.f20732g = textView;
        m24253h(textView, this.f20729d);
        imageView.setOnClickListener(new a());
        imageView.setImageResource(m24248c());
        this.f20732g.setBackgroundResource(m24247b());
        this.f20732g.setTextColor(m24246a());
        return this.f20731f;
    }

    /* JADX INFO: renamed from: e */
    public void m24250e() {
        m24251f(null);
    }

    /* JADX INFO: renamed from: f */
    public void m24251f(InterfaceC0714r interfaceC0714r) {
        if (this.f20727b == null) {
            return;
        }
        C8770c.m36077c().m36095s(0);
        this.f20729d = 0;
        TextView textView = this.f20732g;
        if (textView != null) {
            textView.setVisibility(8);
        }
        C1672g.m9085d().mo9080g().clearStreamUnread().mo21261L(new C4334a());
        if (!C1250b1.m6807p0()) {
            m24254i(interfaceC0714r);
            return;
        }
        Intent intent = new Intent(this.f20727b, (Class<?>) NotificationStreamActivity.class);
        if (interfaceC0714r != null) {
            intent.putExtra("SEND_DATA_MODEL_FOCUS_EVENTS_EXTRA", true);
        }
        this.f20727b.startActivityForResult(intent, 20110);
        if (NativeGLInterface.nativeUserGameSettingsGetReducedMotion()) {
            this.f20727b.overridePendingTransition(0, 0);
        } else {
            this.f20727b.overridePendingTransition(C1273h0.f5171b, R.anim.fade_out);
        }
    }

    /* JADX INFO: renamed from: g */
    public final void m24252g(int i10) {
        this.f20729d = i10;
        m24253h((TextView) this.f20731f.getActionView().findViewById(C1291n0.f5264Z), this.f20729d);
    }

    /* JADX INFO: renamed from: h */
    public final void m24253h(TextView textView, int i10) {
        if (i10 <= 0) {
            textView.setVisibility(8);
            return;
        }
        textView.setVisibility(0);
        if (i10 > 99) {
            textView.setText(textView.getContext().getString(C1303r0.f5417Q));
        } else {
            textView.setText(C13277e.m50741a(i10));
        }
    }

    /* JADX INFO: renamed from: i */
    public final void m24254i(InterfaceC0714r interfaceC0714r) {
        Point screenSize = DeviceUtils.getScreenSize(this.f20727b);
        int dimensionPixelSize = this.f20727b.getResources().getDimensionPixelSize(C1285l0.f5202c);
        int dimensionPixelSize2 = this.f20727b.getResources().getDimensionPixelSize(C1285l0.f5201b);
        int iM6845e = (int) C1267f2.m6845e(this.f20727b, 80);
        int iM6845e2 = (int) C1267f2.m6845e(this.f20727b, 420);
        int i10 = ((screenSize.y - dimensionPixelSize2) - dimensionPixelSize) - iM6845e;
        int iM6845e3 = (int) C1267f2.m6845e(this.f20727b, 15);
        C1265f0 c1265f0 = new C1265f0();
        c1265f0.m23424r2(2, 0);
        Bundle bundle = new Bundle();
        bundle.putInt("dialogWidth", iM6845e2);
        bundle.putInt("dialogHeight", i10);
        bundle.putInt("dialogGravity", 53);
        bundle.putInt("dialogOffsetY", dimensionPixelSize);
        bundle.putInt("dialogOffsetX", iM6845e3);
        bundle.putString("DEFAULT_URL", C1250b1.m6825y0());
        c1265f0.m23463O1(bundle);
        if (interfaceC0714r != null) {
            c1265f0.mo3649a().mo3678a(interfaceC0714r);
        }
        c1265f0.mo23426t2(this.f20727b.m23624l1(), "NOTIFICATION_STREAM_TAG");
    }

    /* JADX INFO: renamed from: j */
    public void m24255j() {
        ComponentCallbacksC4919q componentCallbacksC4919qM23340n0 = this.f20727b.m23624l1().m23340n0("NOTIFICATION_STREAM_TAG");
        if (componentCallbacksC4919qM23340n0 != null && componentCallbacksC4919qM23340n0.m23538x0()) {
            C8770c.m36077c().m36095s(0);
        }
        m24252g(C8770c.m36077c().m36081e());
    }

    public C5224d(ComponentCallbacksC4919q componentCallbacksC4919q, InterfaceC7598c interfaceC7598c) {
        this.f20726a = "NOTIFICATION_STREAM_TAG";
        this.f20729d = -1;
        ActivityC4929v activityC4929vM23516p = componentCallbacksC4919q.m23516p();
        this.f20727b = activityC4929vM23516p;
        this.f20728c = interfaceC7598c;
        Resources resources = activityC4929vM23516p.getResources();
        this.f20730e = resources != null ? resources.getColor(C1282k0.f5190i) : -12303292;
    }
}
