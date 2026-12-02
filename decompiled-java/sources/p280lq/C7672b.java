package p280lq;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.squareup.workflow1.p052ui.WorkflowViewStub;
import p253kq.C7332a;
import p253kq.C7333b;
import p438s5.C10881b;
import p438s5.InterfaceC10880a;

/* JADX INFO: renamed from: lq.b */
/* JADX INFO: loaded from: classes3.dex */
public final class C7672b implements InterfaceC10880a {

    /* JADX INFO: renamed from: a */
    @NonNull
    public final CoordinatorLayout f29237a;

    /* JADX INFO: renamed from: b */
    @NonNull
    public final WorkflowViewStub f29238b;

    /* JADX INFO: renamed from: c */
    @NonNull
    public final FloatingActionButton f29239c;

    public C7672b(@NonNull CoordinatorLayout coordinatorLayout, @NonNull WorkflowViewStub workflowViewStub, @NonNull FloatingActionButton floatingActionButton) {
        this.f29237a = coordinatorLayout;
        this.f29238b = workflowViewStub;
        this.f29239c = floatingActionButton;
    }

    @NonNull
    /* JADX INFO: renamed from: a */
    public static C7672b m31730a(@NonNull View view) {
        int i10 = C7332a.f28350a;
        WorkflowViewStub workflowViewStub = (WorkflowViewStub) C10881b.m43000a(view, i10);
        if (workflowViewStub != null) {
            i10 = C7332a.f28351b;
            FloatingActionButton floatingActionButton = (FloatingActionButton) C10881b.m43000a(view, i10);
            if (floatingActionButton != null) {
                return new C7672b((CoordinatorLayout) view, workflowViewStub, floatingActionButton);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    /* JADX INFO: renamed from: c */
    public static C7672b m31731c(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        View viewInflate = layoutInflater.inflate(C7333b.f28355b, viewGroup, false);
        if (z10) {
            viewGroup.addView(viewInflate);
        }
        return m31730a(viewInflate);
    }

    @Override // p438s5.InterfaceC10880a
    @NonNull
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public CoordinatorLayout getRoot() {
        return this.f29237a;
    }
}
