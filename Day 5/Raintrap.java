
class Rain {
    public int trap(int[] height) {
        int n = height.length;
        if (n == 0) {
            return 0;
        }
        int[] leftMax = new int[n];
        int[] rightMax = new int[n];
        leftMax[0] = height[0];
        for (int i = 1; i < n; i++) {
            leftMax[i] = Math.max(leftMax[i - 1], height[i]);
        }
        rightMax[n - 1] = height[n - 1];
        for (int i = n - 2; i >= 0; i--) {
            rightMax[i] = Math.max(rightMax[i + 1], height[i]);
        }
        int totalunits = 0;
        for (int i = 0; i < n; i++) {
            int waterL = Math.min(leftMax[i], rightMax[i]);
            int water = waterL - height[i];
            totalunits += water;
        }
        return totalunits;
    }
}
public class Raintrap {
    public static void main(String[] args) {
        Rain rain = new Rain();
        int[] height = {4, 2, 0, 3, 2, 5};
        int result = rain.trap(height);
        System.out.println("Trapped Rain Water: " + result);
    }
}
