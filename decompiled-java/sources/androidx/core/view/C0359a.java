package androidx.core.view;

import android.os.Bundle;
import android.text.style.ClickableSpan;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.accessibility.AccessibilityNodeProvider;
import java.lang.ref.WeakReference;
import java.util.Collections;
import java.util.List;
import p207j2.C6721e;
import p580y2.C13038p;
import p580y2.C13039q;

/* JADX INFO: renamed from: androidx.core.view.a */
/* JADX INFO: loaded from: classes.dex */
public class C0359a {

    /* JADX INFO: renamed from: c */
    public static final View.AccessibilityDelegate f2040c = new View.AccessibilityDelegate();

    /* JADX INFO: renamed from: a */
    public final View.AccessibilityDelegate f2041a;

    /* JADX INFO: renamed from: b */
    public final View.AccessibilityDelegate f2042b;

    /* JADX INFO: renamed from: androidx.core.view.a$a */
    public static final class a extends View.AccessibilityDelegate {

        /* JADX INFO: renamed from: a */
        public final C0359a f2043a;

        public a(C0359a c0359a) {
            this.f2043a = c0359a;
        }

        @Override // android.view.View.AccessibilityDelegate
        public boolean dispatchPopulateAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
            return this.f2043a.mo2036a(view, accessibilityEvent);
        }

        @Override // android.view.View.AccessibilityDelegate
        public AccessibilityNodeProvider getAccessibilityNodeProvider(View view) {
            C13039q c13039qMo2037b = this.f2043a.mo2037b(view);
            if (c13039qMo2037b != null) {
                return (AccessibilityNodeProvider) c13039qMo2037b.m49824e();
            }
            return null;
        }

        @Override // android.view.View.AccessibilityDelegate
        public void onInitializeAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
            this.f2043a.mo2040f(view, accessibilityEvent);
        }

        @Override // android.view.View.AccessibilityDelegate
        public void onInitializeAccessibilityNodeInfo(View view, AccessibilityNodeInfo accessibilityNodeInfo) {
            C13038p c13038pM49708O0 = C13038p.m49708O0(accessibilityNodeInfo);
            c13038pM49708O0.m49726F0(C0400o0.m2252U(view));
            c13038pM49708O0.m49794w0(C0400o0.m2247P(view));
            c13038pM49708O0.m49718B0(C0400o0.m2286o(view));
            c13038pM49708O0.m49734J0(C0400o0.m2233G(view));
            this.f2043a.mo2041g(view, c13038pM49708O0);
            c13038pM49708O0.m49758d(accessibilityNodeInfo.getText(), view);
            List<C13038p.a> listM2035c = C0359a.m2035c(view);
            for (int i10 = 0; i10 < listM2035c.size(); i10++) {
                c13038pM49708O0.m49754b(listM2035c.get(i10));
            }
        }

        @Override // android.view.View.AccessibilityDelegate
        public void onPopulateAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
            this.f2043a.mo2042h(view, accessibilityEvent);
        }

        @Override // android.view.View.AccessibilityDelegate
        public boolean onRequestSendAccessibilityEvent(ViewGroup viewGroup, View view, AccessibilityEvent accessibilityEvent) {
            return this.f2043a.mo2043i(viewGroup, view, accessibilityEvent);
        }

        @Override // android.view.View.AccessibilityDelegate
        public boolean performAccessibilityAction(View view, int i10, Bundle bundle) {
            return this.f2043a.mo2044j(view, i10, bundle);
        }

        @Override // android.view.View.AccessibilityDelegate
        public void sendAccessibilityEvent(View view, int i10) {
            this.f2043a.mo2046l(view, i10);
        }

        @Override // android.view.View.AccessibilityDelegate
        public void sendAccessibilityEventUnchecked(View view, AccessibilityEvent accessibilityEvent) {
            this.f2043a.mo2047m(view, accessibilityEvent);
        }
    }

    public C0359a() {
        this(f2040c);
    }

    /* JADX INFO: renamed from: c */
    public static List<C13038p.a> m2035c(View view) {
        List<C13038p.a> list = (List) view.getTag(C6721e.f25907H);
        return list == null ? Collections.EMPTY_LIST : list;
    }

    /* JADX INFO: renamed from: a */
    public boolean mo2036a(View view, AccessibilityEvent accessibilityEvent) {
        return this.f2041a.dispatchPopulateAccessibilityEvent(view, accessibilityEvent);
    }

    /* JADX INFO: renamed from: b */
    public C13039q mo2037b(View view) {
        AccessibilityNodeProvider accessibilityNodeProvider = this.f2041a.getAccessibilityNodeProvider(view);
        if (accessibilityNodeProvider != null) {
            return new C13039q(accessibilityNodeProvider);
        }
        return null;
    }

    /* JADX INFO: renamed from: d */
    public View.AccessibilityDelegate m2038d() {
        return this.f2042b;
    }

    /* JADX INFO: renamed from: e */
    public final boolean m2039e(ClickableSpan clickableSpan, View view) {
        if (clickableSpan != null) {
            ClickableSpan[] clickableSpanArrM49713q = C13038p.m49713q(view.createAccessibilityNodeInfo().getText());
            for (int i10 = 0; clickableSpanArrM49713q != null && i10 < clickableSpanArrM49713q.length; i10++) {
                if (clickableSpan.equals(clickableSpanArrM49713q[i10])) {
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: f */
    public void mo2040f(View view, AccessibilityEvent accessibilityEvent) {
        this.f2041a.onInitializeAccessibilityEvent(view, accessibilityEvent);
    }

    /* JADX INFO: renamed from: g */
    public void mo2041g(View view, C13038p c13038p) {
        this.f2041a.onInitializeAccessibilityNodeInfo(view, c13038p.m49742N0());
    }

    /* JADX INFO: renamed from: h */
    public void mo2042h(View view, AccessibilityEvent accessibilityEvent) {
        this.f2041a.onPopulateAccessibilityEvent(view, accessibilityEvent);
    }

    /* JADX INFO: renamed from: i */
    public boolean mo2043i(ViewGroup viewGroup, View view, AccessibilityEvent accessibilityEvent) {
        return this.f2041a.onRequestSendAccessibilityEvent(viewGroup, view, accessibilityEvent);
    }

    /* JADX INFO: renamed from: j */
    public boolean mo2044j(View view, int i10, Bundle bundle) {
        List<C13038p.a> listM2035c = m2035c(view);
        boolean zPerformAccessibilityAction = false;
        for (int i11 = 0; i11 < listM2035c.size(); i11++) {
            C13038p.a aVar = listM2035c.get(i11);
            if (aVar.m49802b() == i10) {
                zPerformAccessibilityAction = aVar.m49804d(view, bundle);
                break;
            }
        }
        if (!zPerformAccessibilityAction) {
            zPerformAccessibilityAction = this.f2041a.performAccessibilityAction(view, i10, bundle);
        }
        return (zPerformAccessibilityAction || i10 != C6721e.f25921a || bundle == null) ? zPerformAccessibilityAction : m2045k(bundle.getInt("ACCESSIBILITY_CLICKABLE_SPAN_ID", -1), view);
    }

    /* JADX INFO: renamed from: k */
    public final boolean m2045k(int i10, View view) {
        WeakReference weakReference;
        SparseArray sparseArray = (SparseArray) view.getTag(C6721e.f25908I);
        if (sparseArray == null || (weakReference = (WeakReference) sparseArray.get(i10)) == null) {
            return false;
        }
        ClickableSpan clickableSpan = (ClickableSpan) weakReference.get();
        if (!m2039e(clickableSpan, view)) {
            return false;
        }
        clickableSpan.onClick(view);
        return true;
    }

    /* JADX INFO: renamed from: l */
    public void mo2046l(View view, int i10) {
        this.f2041a.sendAccessibilityEvent(view, i10);
    }

    /* JADX INFO: renamed from: m */
    public void mo2047m(View view, AccessibilityEvent accessibilityEvent) {
        this.f2041a.sendAccessibilityEventUnchecked(view, accessibilityEvent);
    }

    public C0359a(View.AccessibilityDelegate accessibilityDelegate) {
        this.f2041a = accessibilityDelegate;
        this.f2042b = new a(this);
    }
}
