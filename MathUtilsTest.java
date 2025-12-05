// 要将这个代码文件上传到 GitHub，你需要执行以下步骤：
//
// 1. 在本地创建一个新的 Git 仓库，或者在 GitHub 网站上新建一个仓库。
// 2. 将这段代码保存为文件，例如 `MathUtilsTest.java`。
// 3. 在本地终端中运行：
//      git init
//      git add MathUtilsTest.java
//      git commit -m "Add MathUtilsTest"
// 4. 将本地仓库连接到 GitHub 仓库：
//      git remote add origin https://github.com/amiciusray-crypto/Codes.git
// 5. 推送到 GitHub：
//      git push -u origin master
//
// 下面是你的代码内容，可以将其保存为 MathUtilsTest.java：

import static org.junit.Assert.assertEquals;
import org.junit.Test;
 
public class MathUtilsTest {
 
    @Test
    public void testAddition() {
        assertEquals(3, MathUtils.add(1, 2));
    }
}
