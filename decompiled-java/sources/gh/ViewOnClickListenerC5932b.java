package gh;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.Point;
import android.graphics.Typeface;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import bh.C1291n0;
import bh.C1303r0;
import bi.C1336h;
import com.roblox.client.components.RbxTextView;
import p121f4.DialogInterfaceOnCancelListenerC4915o;
import p340ok.C9721q;
import p420rh.C10722b;

/* JADX INFO: renamed from: gh.b */
/* JADX INFO: loaded from: classes2.dex */
public class ViewOnClickListenerC5932b extends DialogInterfaceOnCancelListenerC4915o implements View.OnClickListener, DialogInterface.OnCancelListener {

    /* JADX INFO: renamed from: v0 */
    public a f23029v0;

    /* JADX INFO: renamed from: w0 */
    public C10722b f23030w0;

    /* JADX INFO: renamed from: gh.b$a */
    public interface a {
        /* JADX INFO: renamed from: a */
        void mo26168a(Activity activity);

        /* JADX INFO: renamed from: b */
        void mo26169b(Context context);

        /* JADX INFO: renamed from: c */
        void mo26170c(Activity activity);

        /* JADX INFO: renamed from: d */
        void mo26171d(boolean z10);
    }

    @Override // p121f4.DialogInterfaceOnCancelListenerC4915o, p121f4.ComponentCallbacksC4919q
    /* JADX INFO: renamed from: F0 */
    public void mo6933F0(Bundle bundle) {
        super.mo6933F0(bundle);
        m23479V1(true);
        m23424r2(1, m23415j2());
    }

    @Override // p121f4.ComponentCallbacksC4919q
    /* JADX INFO: renamed from: J0 */
    public View mo6840J0(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        this.f23030w0 = C10722b.m42209c(layoutInflater, viewGroup, false);
        m26179u2();
        return this.f23030w0.getRoot();
    }

    @Override // p121f4.DialogInterfaceOnCancelListenerC4915o, p121f4.ComponentCallbacksC4919q
    /* JADX INFO: renamed from: M0 */
    public void mo7016M0() {
        Dialog dialogM23413h2 = m23413h2();
        if (dialogM23413h2 != null && m23476U()) {
            dialogM23413h2.setDismissMessage(null);
        }
        super.mo7016M0();
        this.f23030w0 = null;
    }

    @Override // p121f4.ComponentCallbacksC4919q
    /* JADX INFO: renamed from: a1 */
    public void mo6969a1() {
        m26181w2();
        super.mo6969a1();
    }

    @Override // p121f4.DialogInterfaceOnCancelListenerC4915o, android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        a aVar = this.f23029v0;
        if (aVar != null) {
            aVar.mo26170c(m23516p());
        } else {
            C9721q.m38945e("RateMeMaybeFragment", "onCancel - mInterface is null");
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (this.f23029v0 == null) {
            C9721q.m38945e("RateMeMaybeFragment", "onClick - mInterface is null");
            return;
        }
        if (view.getId() == C1291n0.f5289m) {
            this.f23029v0.mo26170c(m23516p());
        } else if (view.getId() == C1291n0.f5293o) {
            this.f23029v0.mo26168a(m23516p());
        } else if (view.getId() == C1291n0.f5295p) {
            this.f23029v0.mo26169b(mo17065v());
        } else if (view.getId() == C1291n0.f5297q) {
            this.f23029v0.mo26171d(false);
        }
        m26180v2();
    }

    /* JADX INFO: renamed from: u2 */
    public final void m26179u2() {
        if (C1336h.m7066a().mo7261b5()) {
            this.f23030w0.f39757d.setTypeface(Typeface.DEFAULT);
            this.f23030w0.f39757d.setText(C1303r0.f5437a);
            this.f23030w0.f39760g.setVisibility(8);
            if (C1336h.m7066a().mo7384s5()) {
                RbxTextView rbxTextView = this.f23030w0.f39757d;
                rbxTextView.setPadding(rbxTextView.getPaddingLeft(), this.f23030w0.f39757d.getPaddingTop(), this.f23030w0.f39757d.getPaddingRight(), 16);
                this.f23030w0.f39761h.setVisibility(8);
                this.f23030w0.f39755b.setVisibility(8);
            }
            this.f23030w0.f39759f.setTextSize(2, 16.0f);
            this.f23030w0.f39758e.setText(C1303r0.f5440b);
        }
        this.f23030w0.f39759f.setOnClickListener(this);
        this.f23030w0.f39758e.setOnClickListener(this);
        this.f23030w0.f39760g.setOnClickListener(this);
        this.f23030w0.f39756c.setOnClickListener(this);
    }

    /* JADX INFO: renamed from: v2 */
    public final void m26180v2() {
        mo12564e2();
    }

    /* JADX INFO: renamed from: w2 */
    public final void m26181w2() {
        Window window = m23413h2().getWindow();
        Point point = new Point();
        if (window != null) {
            window.getWindowManager().getDefaultDisplay().getSize(point);
            window.setLayout(Math.min(Math.min(point.x, point.y), 950), -2);
            window.setGravity(17);
        }
    }

    /* JADX INFO: renamed from: x2 */
    public void m26182x2(a aVar) {
        this.f23029v0 = aVar;
    }
}
