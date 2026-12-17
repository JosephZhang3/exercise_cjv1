package io;

import java.io.*;
import java.nio.channels.FileChannel;
import java.nio.file.Paths;
import java.nio.file.StandardOpenOption;
import java.util.List;

public class MergeFiles {

    //    3. 使用NIO的Channel
//    Java NIO提供了更高效的文件操作方法,特别是对于大文件。
    public static void mergeFiles(String file1, String file2, String mergedFile) throws IOException {
        try (FileChannel sourceChannel1 = FileChannel.open(Paths.get(file1), StandardOpenOption.READ);
             FileChannel sourceChannel2 = FileChannel.open(Paths.get(file2), StandardOpenOption.READ);
             FileChannel destChannel = FileChannel.open(Paths.get(mergedFile),
                     StandardOpenOption.CREATE, StandardOpenOption.WRITE)) {

            destChannel.transferFrom(sourceChannel1, 0, sourceChannel1.size());
            destChannel.transferFrom(sourceChannel2, sourceChannel1.size(), sourceChannel2.size());
        }
    }
//    优点:
//
//    非常高效,特别是对大文件
//            支持直接内存传输,减少复制操作
//    缺点:
//
//    代码相对复杂
//            可能需要额外的异常处理
//    性能比较与分析
//    为了比较这些方法的性能,我们进行了一系列测试。测试环境如下:
//
//    CPU: Intel Core i7-9700K
//    RAM: 32GB DDR4
//    Storage: NVMe SSD
//    Java版本: OpenJDK 11
//    我们测试了合并两个大小为100MB的文件。每种方法测试10次,取平均值。结果如下:
//
//    方法	平均执行时间(ms)	内存使用(MB)
//    FileInputStream/FileOutputStream	1250	5
//    BufferedReader/BufferedWriter	980	8
//    NIO Channel	320	4
//    从结果可以看出:
//
//    NIO Channel方法在速度和内存使用上都表现最佳。
//    BufferedReader/BufferedWriter比基本的InputStream/OutputStream快约22%,但消耗更多内存。
//    对于大文件,NIO Channel方法的优势更加明显,速度提升可达300%以上。


    //    高级技巧与最佳实践
//1. 使用内存映射文件
//    对于非常大的文件,可以考虑使用内存映射文件(Memory-Mapped Files)。
    public static void mergeFilesWithMappedByteBuffer(String file1, String file2, String mergedFile) throws IOException {
        try (FileChannel sourceChannel1 = FileChannel.open(Paths.get(file1), StandardOpenOption.READ);
             FileChannel sourceChannel2 = FileChannel.open(Paths.get(file2), StandardOpenOption.READ);
             FileChannel destChannel = FileChannel.open(Paths.get(mergedFile),
                     StandardOpenOption.CREATE, StandardOpenOption.WRITE, StandardOpenOption.READ)) {

            long size1 = sourceChannel1.size();
            long size2 = sourceChannel2.size();
//只是逻辑上映射到内存中，实际不从硬盘读取到内存中然后从内存写入硬盘这样反复倒腾，而是通过硬盘驱动器读写，数据不出硬盘
            destChannel.write(sourceChannel1.map(FileChannel.MapMode.READ_ONLY, 0, size1), 0);
            destChannel.write(sourceChannel2.map(FileChannel.MapMode.READ_ONLY, 0, size2), size1);
        }
    }
//    这种方法可以处理超过2GB的大文件,并且在某些情况下比普通的NIO方法更快。


//            2. 并行处理
//    对于多核系统,可以考虑使用并行流来加速处理:

    public static void mergeFilesParallel(List<String> files, String mergedFile) throws IOException {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(mergedFile))) {
            files.parallelStream().forEach(file -> {
                try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
                    String line;
                    while ((line = reader.readLine()) != null) {
                        writer.write(line);
                        writer.newLine();
                    }
                } catch (IOException e) {
                    throw new UncheckedIOException(e);
                }
            });
        }
    }
//    这种方法特别适合合并多个小文件。
}
