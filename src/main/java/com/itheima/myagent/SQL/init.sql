CREATE TABLE Bank (
                      id BIGINT PRIMARY KEY,
                      userId BIGINT,
                      name VARCHAR(255),
                      createTime VARCHAR(255),
                      updateTime VARCHAR(255),
                      description VARCHAR(255)
);
CREATE TABLE QuestionBank (
                              id BIGINT PRIMARY KEY,
                              userId BIGINT,
                              questionId BIGINT,
                              BankId BIGINT,
                              createTime VARCHAR(255),
                              updateTime VARCHAR(255)
);
CREATE TABLE Question (
                          id BIGINT PRIMARY KEY,
                          title VARCHAR(255),
                          content TEXT,
                          answer TEXT,
                          BankId VARCHAR(255),
                          createTime VARCHAR(255),
                          updateTime VARCHAR(255),
                          userId VARCHAR(255),
                          status VARCHAR(50)
);