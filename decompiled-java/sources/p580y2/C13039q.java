package p580y2;

import android.os.Bundle;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.accessibility.AccessibilityNodeProvider;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: y2.q */
/* JADX INFO: loaded from: classes.dex */
public class C13039q {

    /* JADX INFO: renamed from: a */
    public final Object f47782a;

    /* JADX INFO: renamed from: y2.q$a */
    public static class a extends AccessibilityNodeProvider {

        /* JADX INFO: renamed from: a */
        public final C13039q f47783a;

        public a(C13039q c13039q) {
            this.f47783a = c13039q;
        }

        @Override // android.view.accessibility.AccessibilityNodeProvider
        public AccessibilityNodeInfo createAccessibilityNodeInfo(int i10) {
            C13038p c13038pMo42933b = this.f47783a.mo42933b(i10);
            if (c13038pMo42933b == null) {
                return null;
            }
            return c13038pMo42933b.m49742N0();
        }

        @Override // android.view.accessibility.AccessibilityNodeProvider
        public List<AccessibilityNodeInfo> findAccessibilityNodeInfosByText(String str, int i10) {
            List<C13038p> listM49823c = this.f47783a.m49823c(str, i10);
            if (listM49823c == null) {
                return null;
            }
            ArrayList arrayList = new ArrayList();
            int size = listM49823c.size();
            for (int i11 = 0; i11 < size; i11++) {
                arrayList.add(listM49823c.get(i11).m49742N0());
            }
            return arrayList;
        }

        @Override // android.view.accessibility.AccessibilityNodeProvider
        public AccessibilityNodeInfo findFocus(int i10) {
            C13038p c13038pMo42934d = this.f47783a.mo42934d(i10);
            if (c13038pMo42934d == null) {
                return null;
            }
            return c13038pMo42934d.m49742N0();
        }

        @Override // android.view.accessibility.AccessibilityNodeProvider
        public boolean performAction(int i10, int i11, Bundle bundle) {
            return this.f47783a.mo42935f(i10, i11, bundle);
        }
    }

    /* JADX INFO: renamed from: y2.q$b */
    public static class b extends a {
        public b(C13039q c13039q) {
            super(c13039q);
        }

        @Override // android.view.accessibility.AccessibilityNodeProvider
        public void addExtraDataToAccessibilityNodeInfo(int i10, AccessibilityNodeInfo accessibilityNodeInfo, String str, Bundle bundle) {
            this.f47783a.m49822a(i10, C13038p.m49708O0(accessibilityNodeInfo), str, bundle);
        }
    }

    public C13039q() {
        this.f47782a = new b(this);
    }

    /* JADX INFO: renamed from: a */
    public void m49822a(int i10, C13038p c13038p, String str, Bundle bundle) {
    }

    /* JADX INFO: renamed from: b */
    public C13038p mo42933b(int i10) {
        return null;
    }

    /* JADX INFO: renamed from: c */
    public List<C13038p> m49823c(String str, int i10) {
        return null;
    }

    /* JADX INFO: renamed from: d */
    public C13038p mo42934d(int i10) {
        return null;
    }

    /* JADX INFO: renamed from: e */
    public Object m49824e() {
        return this.f47782a;
    }

    /* JADX INFO: renamed from: f */
    public boolean mo42935f(int i10, int i11, Bundle bundle) {
        return false;
    }

    public C13039q(Object obj) {
        this.f47782a = obj;
    }
}
