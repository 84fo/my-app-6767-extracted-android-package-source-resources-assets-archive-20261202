package p065d3;

import android.widget.ListView;

/* JADX INFO: renamed from: d3.g */
/* JADX INFO: loaded from: classes.dex */
public class C3550g extends AbstractViewOnTouchListenerC3544a {

    /* JADX INFO: renamed from: s */
    public final ListView f15336s;

    public C3550g(ListView listView) {
        super(listView);
        this.f15336s = listView;
    }

    @Override // p065d3.AbstractViewOnTouchListenerC3544a
    /* JADX INFO: renamed from: a */
    public boolean mo18762a(int i10) {
        return false;
    }

    @Override // p065d3.AbstractViewOnTouchListenerC3544a
    /* JADX INFO: renamed from: b */
    public boolean mo18763b(int i10) {
        ListView listView = this.f15336s;
        int count = listView.getCount();
        if (count == 0) {
            return false;
        }
        int childCount = listView.getChildCount();
        int firstVisiblePosition = listView.getFirstVisiblePosition();
        int i11 = firstVisiblePosition + childCount;
        if (i10 > 0) {
            if (i11 >= count && listView.getChildAt(childCount - 1).getBottom() <= listView.getHeight()) {
                return false;
            }
        } else {
            if (i10 >= 0) {
                return false;
            }
            if (firstVisiblePosition <= 0 && listView.getChildAt(0).getTop() >= 0) {
                return false;
            }
        }
        return true;
    }

    @Override // p065d3.AbstractViewOnTouchListenerC3544a
    /* JADX INFO: renamed from: j */
    public void mo18769j(int i10, int i11) {
        this.f15336s.scrollListBy(i11);
    }
}
