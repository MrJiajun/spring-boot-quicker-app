package kingdee.fm.designMode.aggregate.iterator;

public class TopicList implements MyList<Topic>{

    private Topic[] topics;

    public TopicList(Topic[] topics){
        this.topics = topics;
    }

    @Override
    public MyIterator<Topic> Iterator() {
        return new TopicIterator(topics);
    }
}
