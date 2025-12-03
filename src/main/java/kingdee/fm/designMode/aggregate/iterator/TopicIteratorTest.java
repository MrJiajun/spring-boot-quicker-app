package kingdee.fm.designMode.aggregate.iterator;

public class TopicIteratorTest {
    public static void main(String[] args) {
        Topic[] topics = new Topic[4];
        topics[0] = new Topic("Topic1");
        topics[1] = new Topic("Topic3");
        topics[2] = new Topic("Topic1");
        topics[3] = new Topic("Topic4");

        TopicList topicList = new TopicList(topics);
        MyIterator<Topic> iterator = topicList.Iterator();

        while (iterator.hasNext()){
            Topic info = iterator.next();
            System.out.println(info.getName());
        }
    }
}
